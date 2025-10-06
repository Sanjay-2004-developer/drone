package com.mbridge.msdk.foundation.same.net;

import com.mbridge.msdk.foundation.same.net.p346b.C7637a;

/* compiled from: IListener.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.e */
/* loaded from: classes3.dex */
public interface InterfaceC7643e<T> {
    void onCancel();

    void onError(C7637a c7637a);

    void onFinish();

    void onNetworking();

    void onPreExecute();

    void onProgressChange(long j2, long j3);

    void onRetry();

    void onSuccess(C7669l<T> c7669l);
}
