package com.bytedance.sdk.component.f.b;

import android.text.TextUtils;
import com.bytedance.sdk.component.b.a.k;
import com.bytedance.sdk.component.b.a.m;
import com.google.common.net.HttpHeaders;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* compiled from: DownloadExecutor.java */
/* loaded from: classes2.dex */
public class a extends c {

    /* renamed from: a, reason: collision with root package name */
    public File f3855a;

    /* renamed from: b, reason: collision with root package name */
    public File f3856b;

    public a(k kVar) {
        super(kVar);
    }

    public void a(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.f3855a = new File(str, str2);
        this.f3856b = new File(str, str2 + ".temp");
    }

    public void a(final com.bytedance.sdk.component.f.a.a aVar) {
        File file = this.f3855a;
        if (file == null || this.f3856b == null) {
            if (aVar != null) {
                aVar.a(this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
                return;
            }
            return;
        }
        if (file.exists() && this.f3855a.length() != 0 && aVar != null) {
            long currentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.f.b bVar = new com.bytedance.sdk.component.f.b(true, 200, "Success", null, null, currentTimeMillis, currentTimeMillis);
            bVar.a(this.f3855a);
            aVar.a(this, bVar);
            return;
        }
        long length = this.f3856b.length();
        final long j2 = length >= 0 ? length : 0L;
        m.a aVar2 = new m.a();
        aVar2.a((Object) b());
        b("Range", "bytes=" + j2 + "-");
        if (TextUtils.isEmpty(this.f3870f)) {
            aVar.a(this, new IOException("Url is Empty"));
            return;
        }
        try {
            aVar2.a(this.f3870f);
            a(aVar2);
            this.f3867c.a(aVar2.a().b()).a(new com.bytedance.sdk.component.b.a.c() { // from class: com.bytedance.sdk.component.f.b.a.1
                @Override // com.bytedance.sdk.component.b.a.c
                public void a(com.bytedance.sdk.component.b.a.b bVar2, IOException iOException) {
                    com.bytedance.sdk.component.f.a.a aVar3 = aVar;
                    if (aVar3 != null) {
                        aVar3.a(a.this, iOException);
                    }
                    a.this.c();
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:102:0x01b7 A[EDGE_INSN: B:102:0x01b7->B:103:0x01b7 BREAK  A[LOOP:1: B:55:0x0162->B:68:0x0198], SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:105:0x01be A[Catch: all -> 0x01c9, TryCatch #6 {all -> 0x01c9, blocks: (B:62:0x017e, B:66:0x018e, B:68:0x0198, B:105:0x01be, B:108:0x01d4, B:110:0x01de, B:112:0x01ea, B:114:0x01f8, B:126:0x0215, B:127:0x0222, B:130:0x0241), top: B:61:0x017e }] */
                /* JADX WARN: Removed duplicated region for block: B:116:0x0250 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:129:0x023e  */
                /* JADX WARN: Removed duplicated region for block: B:131:0x0240  */
                /* JADX WARN: Removed duplicated region for block: B:132:0x01cc  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x016c A[Catch: all -> 0x025f, TRY_LEAVE, TryCatch #11 {all -> 0x025f, blocks: (B:49:0x014b, B:51:0x0151, B:53:0x0155, B:54:0x015b, B:55:0x0162, B:57:0x016c), top: B:48:0x014b }] */
                /* JADX WARN: Type inference failed for: r13v1 */
                @Override // com.bytedance.sdk.component.b.a.c
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void a(com.bytedance.sdk.component.b.a.b r29, com.bytedance.sdk.component.b.a.o r30) throws java.io.IOException {
                    /*
                        Method dump skipped, instructions count: 690
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.f.b.a.AnonymousClass1.a(com.bytedance.sdk.component.b.a.b, com.bytedance.sdk.component.b.a.o):void");
                }
            });
        } catch (IllegalArgumentException unused) {
            aVar.a(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x01f5, code lost:
    
        r5.seek(r14);
        r5.write(r0, 0, r9);
        r14 = r14 + r9;
        r9 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0291 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01da A[Catch: all -> 0x02a2, TryCatch #1 {all -> 0x02a2, blocks: (B:66:0x01b6, B:68:0x01bc, B:70:0x01c0, B:71:0x01c6, B:72:0x01cd, B:74:0x01da, B:76:0x01ea, B:81:0x01f5, B:89:0x020b, B:98:0x0227, B:100:0x022f, B:102:0x0239, B:104:0x0243, B:126:0x026c, B:129:0x0283, B:142:0x021d), top: B:65:0x01b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0206 A[EDGE_INSN: B:86:0x0206->B:87:0x0206 BREAK  A[LOOP:1: B:72:0x01cd->B:83:0x0201], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x020b A[Catch: all -> 0x02a2, TryCatch #1 {all -> 0x02a2, blocks: (B:66:0x01b6, B:68:0x01bc, B:70:0x01c0, B:71:0x01c6, B:72:0x01cd, B:74:0x01da, B:76:0x01ea, B:81:0x01f5, B:89:0x020b, B:98:0x0227, B:100:0x022f, B:102:0x0239, B:104:0x0243, B:126:0x026c, B:129:0x0283, B:142:0x021d), top: B:65:0x01b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0227 A[Catch: all -> 0x02a2, TryCatch #1 {all -> 0x02a2, blocks: (B:66:0x01b6, B:68:0x01bc, B:70:0x01c0, B:71:0x01c6, B:72:0x01cd, B:74:0x01da, B:76:0x01ea, B:81:0x01f5, B:89:0x020b, B:98:0x0227, B:100:0x022f, B:102:0x0239, B:104:0x0243, B:126:0x026c, B:129:0x0283, B:142:0x021d), top: B:65:0x01b6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.f.b a() {
        /*
            Method dump skipped, instructions count: 747
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.f.b.a.a():com.bytedance.sdk.component.f.b");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean e(Map<String, String> map) {
        if (TextUtils.equals(map.get(HttpHeaders.ACCEPT_RANGES), "bytes") || TextUtils.equals(map.get("accept-ranges"), "bytes")) {
            return true;
        }
        String str = map.get(HttpHeaders.CONTENT_RANGE);
        if (TextUtils.isEmpty(str)) {
            str = map.get("content-range");
        }
        return str != null && str.startsWith("bytes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long f(Map<String, String> map) {
        String str;
        if (map.containsKey("content-length")) {
            str = map.get("content-length");
        } else {
            str = map.containsKey(HttpHeaders.CONTENT_LENGTH) ? map.get(HttpHeaders.CONTENT_LENGTH) : null;
        }
        if (TextUtils.isEmpty(str) || str == null) {
            return 0L;
        }
        try {
            return Long.valueOf(str).longValue();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean g(Map<String, String> map) {
        return TextUtils.equals(map.get(HttpHeaders.CONTENT_ENCODING), "gzip");
    }

    protected void a(long j2, long j3, com.bytedance.sdk.component.f.a.a aVar) {
        if (aVar != null) {
            aVar.a(this, j2, j3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            this.f3855a.delete();
        } catch (Throwable unused) {
        }
        try {
            this.f3856b.delete();
        } catch (Throwable unused2) {
        }
    }
}
