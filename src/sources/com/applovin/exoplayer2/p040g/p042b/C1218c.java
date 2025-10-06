package com.applovin.exoplayer2.p040g.p042b;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.g.b.c */
/* loaded from: classes.dex */
public final class C1218c {

    /* renamed from: Jr */
    private final ByteArrayOutputStream f3946Jr;

    /* renamed from: Js */
    private final DataOutputStream f3947Js;

    public C1218c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f3946Jr = byteArrayOutputStream;
        this.f3947Js = new DataOutputStream(byteArrayOutputStream);
    }

    /* renamed from: a */
    public byte[] m4770a(C1216a c1216a) {
        this.f3946Jr.reset();
        try {
            m4769a(this.f3947Js, c1216a.f3940Jm);
            m4769a(this.f3947Js, c1216a.f3941Jn != null ? c1216a.f3941Jn : "");
            this.f3947Js.writeLong(c1216a.f3942Jo);
            this.f3947Js.writeLong(c1216a.f3943Jp);
            this.f3947Js.write(c1216a.f3944Jq);
            this.f3947Js.flush();
            return this.f3946Jr.toByteArray();
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* renamed from: a */
    private static void m4769a(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }
}
