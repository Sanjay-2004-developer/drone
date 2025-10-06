package com.bytedance.sdk.component.p179d.p182c.p183a.p184a;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: Util.java */
/* renamed from: com.bytedance.sdk.component.d.c.a.a.d */
/* loaded from: classes2.dex */
final class C2365d {

    /* renamed from: a */
    static final Charset f8102a = Charset.forName(C7963C.ASCII_NAME);

    /* renamed from: b */
    static final Charset f8103b = Charset.forName(C7963C.UTF8_NAME);

    /* renamed from: a */
    static void m12572a(File file) throws IOException {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            throw new IOException("not a readable directory: " + file);
        }
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                m12572a(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete file: " + file2);
            }
        }
    }
}
