package com.xx.blbl.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.xx.blbl.R;

/** Original spelling retained for XML and source compatibility. */
public final class WrapContentGirdLayoutManager extends GridLayoutManager {
    private boolean trapBottomEdge;
    private boolean trapTopEdge;

    public WrapContentGirdLayoutManager(Context context, int spanCount) {
        super(context, spanCount);
    }

    public WrapContentGirdLayoutManager(
            Context context, int spanCount, int orientation, boolean reverseLayout) {
        super(context, spanCount, orientation, reverseLayout);
    }

    public WrapContentGirdLayoutManager(
            Context context, AttributeSet attributes, int defStyleAttr, int defStyleRes) {
        super(context, attributes, defStyleAttr, defStyleRes);
    }

    public WrapContentGirdLayoutManager setTrapVerticalEdges(boolean trapTop, boolean trapBottom) {
        this.trapTopEdge = trapTop;
        this.trapBottomEdge = trapBottom;
        return this;
    }

    @Override
    public boolean supportsPredictiveItemAnimations() {
        return false;
    }

    @Override
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IndexOutOfBoundsException failure) {
            failure.printStackTrace();
            Log.e("LayoutManager", String.valueOf(failure.getMessage()));
        }
    }

    private static View focusTarget(View itemView) {
        if (itemView == null) return null;
        View clickable = itemView.findViewById(R.id.click_view);
        return clickable != null ? clickable : itemView;
    }

    @Override
    public View onInterceptFocusSearch(View focused, int direction) {
        if (getOrientation() == VERTICAL
                && (direction == View.FOCUS_DOWN || direction == View.FOCUS_UP)) {
            View itemView = findContainingItemView(focused);
            if (itemView != null) {
                int pos = getPosition(itemView);
                int count = getItemCount();
                int span = Math.max(1, getSpanCount());
                if (pos != RecyclerView.NO_POSITION && count > 0) {
                    if (direction == View.FOCUS_DOWN) {
                        int target = pos + span;
                        boolean partialLastRow = false;
                        if (target >= count) {
                            int nextRowStart = ((pos / span) + 1) * span;
                            if (nextRowStart < count) {
                                target = count - 1;
                                partialLastRow = true;
                            } else if (trapBottomEdge) {
                                return focused;
                            } else {
                                return super.onInterceptFocusSearch(focused, direction);
                            }
                        }
                        View nextView = findViewByPosition(target);
                        if (nextView == null) {
                            scrollToPosition(target);
                            return focused;
                        }
                        if (partialLastRow) {
                            return focusTarget(nextView);
                        }
                    } else if (direction == View.FOCUS_UP) {
                        int target = pos - span;
                        if (target < 0) {
                            if (trapTopEdge) return focused;
                            return super.onInterceptFocusSearch(focused, direction);
                        }
                        View prevView = findViewByPosition(target);
                        if (prevView == null) {
                            scrollToPosition(target);
                            return focused;
                        }
                    }
                }
            }
        }
        return super.onInterceptFocusSearch(focused, direction);
    }

    @Override
    public View onFocusSearchFailed(
            View focused,
            int focusDirection,
            RecyclerView.Recycler recycler,
            RecyclerView.State state) {
        View result = super.onFocusSearchFailed(focused, focusDirection, recycler, state);
        if (result == null && getOrientation() == VERTICAL) {
            if ((focusDirection == View.FOCUS_DOWN && trapBottomEdge)
                    || (focusDirection == View.FOCUS_UP && trapTopEdge)) {
                return focused;
            }
        }
        return result;
    }
}
