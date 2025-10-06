package com.unad.sdk;

import android.content.Context;

/* compiled from: BaseAd.java */
/* renamed from: com.unad.sdk.e */
/* loaded from: classes4.dex */
public class C8706e {
    protected boolean requestBoolean = false;
    protected boolean loadSuccessBoolean = false;
    protected boolean showBoolean = false;
    protected boolean clickBoolean = false;
    protected boolean rewardBoolean = false;
    protected boolean isUpdateLogBoolean = true;

    protected void clearSatus() {
        this.requestBoolean = false;
        this.loadSuccessBoolean = false;
        this.showBoolean = false;
        this.clickBoolean = false;
        this.rewardBoolean = false;
    }

    protected void clickLogs(Context context, String str, String str2, String str3) {
        if (this.isUpdateLogBoolean) {
            if (this.clickBoolean) {
                C8703b.m29192a().m29204c(context, str, str2, str3);
            } else {
                this.clickBoolean = true;
                C8703b.m29192a().m29200a(context, str, str2, str3);
            }
        }
    }

    protected void loadSuccessLogs(Context context, String str, String str2, String str3) {
        if (this.isUpdateLogBoolean) {
            if (this.loadSuccessBoolean) {
                C8703b.m29192a().m29205d(context, str, str2, str3);
            } else {
                this.loadSuccessBoolean = true;
                C8703b.m29192a().m29203b(context, str, str2, str3);
            }
        }
    }

    protected void requestLogs(Context context, String str, String str2, String str3) {
        if (this.isUpdateLogBoolean) {
            if (this.requestBoolean) {
                C8703b.m29192a().m29206e(context, str, str2, str3);
            } else {
                this.requestBoolean = true;
                C8703b.m29192a().m29209h(context, str, str2, str3);
            }
        }
    }

    protected void rewardLogs(Context context, String str, String str2, String str3) {
        if (this.isUpdateLogBoolean) {
            if (this.rewardBoolean) {
                C8703b.m29192a().m29207f(context, str, str2, str3);
            } else {
                this.rewardBoolean = true;
                C8703b.m29192a().m29210i(context, str, str2, str3);
            }
        }
    }

    protected void sendErrorLogs(Context context, String str, String str2, String str3, String str4) {
        if (this.isUpdateLogBoolean) {
            C8703b.m29192a().m29201a(context, str, str2 + "#" + str3, str4, str2);
        }
    }

    protected void showLogs(Context context, String str, String str2, String str3) {
        if (this.isUpdateLogBoolean) {
            if (this.showBoolean) {
                C8703b.m29192a().m29208g(context, str, str2, str3);
            } else {
                this.showBoolean = true;
                C8703b.m29192a().m29211j(context, str, str2, str3);
            }
        }
    }
}
