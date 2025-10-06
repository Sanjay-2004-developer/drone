package com.bykv.p106vk.openvk.component.video.p107a.p111b;

import com.bykv.p106vk.openvk.component.video.p107a.p118c.C1912a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: RandomAccessFileWrapper.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.b.h */
/* loaded from: classes.dex */
class C1907h {

    /* renamed from: a */
    private final RandomAccessFile f6028a;

    C1907h(File file, String str) throws a {
        try {
            this.f6028a = new RandomAccessFile(file, str);
        } catch (FileNotFoundException e2) {
            throw new a(e2);
        }
    }

    /* renamed from: a */
    void m10336a(long j2) throws a {
        try {
            this.f6028a.seek(j2);
        } catch (IOException e2) {
            throw new a(e2);
        }
    }

    /* renamed from: a */
    void m10337a(byte[] bArr, int i2, int i3) throws a {
        try {
            this.f6028a.write(bArr, i2, i3);
        } catch (IOException e2) {
            throw new a(e2);
        }
    }

    /* renamed from: a */
    int m10334a(byte[] bArr) throws a {
        try {
            return this.f6028a.read(bArr);
        } catch (IOException e2) {
            throw new a(e2);
        }
    }

    /* renamed from: a */
    void m10335a() {
        C1912a.m10364a(this.f6028a);
    }

    /* compiled from: RandomAccessFileWrapper.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.h$a */
    static class a extends Exception {
        a(Throwable th) {
            super(th);
        }
    }
}
