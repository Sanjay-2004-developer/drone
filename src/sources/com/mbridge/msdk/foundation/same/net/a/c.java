package com.mbridge.msdk.foundation.same.net.a;

import java.io.ByteArrayOutputStream;
import java.nio.channels.WritableByteChannel;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.net.UrlRequest;

/* compiled from: DefaultCronetCallback.java */
/* loaded from: classes3.dex */
public final class c extends UrlRequest.Callback {

    /* renamed from: a, reason: collision with root package name */
    ByteArrayOutputStream f13786a = null;

    /* renamed from: b, reason: collision with root package name */
    WritableByteChannel f13787b = null;

    /* renamed from: c, reason: collision with root package name */
    com.mbridge.msdk.foundation.same.net.f.b f13788c = null;

    /* renamed from: d, reason: collision with root package name */
    AtomicBoolean f13789d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    BlockingQueue<b> f13790e;

    public c(BlockingQueue<b> blockingQueue) {
        this.f13790e = blockingQueue;
    }
}
