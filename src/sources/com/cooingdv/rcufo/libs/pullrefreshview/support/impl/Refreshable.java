package com.cooingdv.rcufo.libs.pullrefreshview.support.impl;

import com.cooingdv.rcufo.libs.pullrefreshview.layout.PullRefreshLayout;

/* loaded from: classes2.dex */
public interface Refreshable {
    boolean onScroll(float f2);

    void onScrollChange(int i2);

    boolean onStartFling(float f2);

    void setPullRefreshLayout(PullRefreshLayout pullRefreshLayout);

    void startRefresh();

    void stopRefresh();
}
