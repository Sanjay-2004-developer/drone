package com.bytedance.sdk.component.p206f.p208b;

import android.text.TextUtils;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2340k;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2342m;
import com.bytedance.sdk.component.p173b.p174a.InterfaceC2322b;
import com.bytedance.sdk.component.p173b.p174a.InterfaceC2332c;
import com.bytedance.sdk.component.p206f.C2483b;
import com.bytedance.sdk.component.p206f.p207a.AbstractC2482a;
import com.google.common.net.HttpHeaders;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* compiled from: DownloadExecutor.java */
/* renamed from: com.bytedance.sdk.component.f.b.a */
/* loaded from: classes2.dex */
public class C2484a extends AbstractC2486c {

    /* renamed from: a */
    public File f8553a;

    /* renamed from: b */
    public File f8554b;

    public C2484a(AbstractC2340k abstractC2340k) {
        super(abstractC2340k);
    }

    /* renamed from: a */
    public void m13242a(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.f8553a = new File(str, str2);
        this.f8554b = new File(str, str2 + ".temp");
    }

    /* renamed from: a */
    public void m13241a(final AbstractC2482a abstractC2482a) {
        File file = this.f8553a;
        if (file == null || this.f8554b == null) {
            if (abstractC2482a != null) {
                abstractC2482a.mo13212a(this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
                return;
            }
            return;
        }
        if (file.exists() && this.f8553a.length() != 0 && abstractC2482a != null) {
            long currentTimeMillis = System.currentTimeMillis();
            C2483b c2483b = new C2483b(true, 200, "Success", null, null, currentTimeMillis, currentTimeMillis);
            c2483b.m13223a(this.f8553a);
            abstractC2482a.mo13211a(this, c2483b);
            return;
        }
        long length = this.f8554b.length();
        final long j2 = length >= 0 ? length : 0L;
        AbstractC2342m.a aVar = new AbstractC2342m.a();
        aVar.m12453a((Object) m13249b());
        m13251b("Range", "bytes=" + j2 + "-");
        if (TextUtils.isEmpty(this.f8568f)) {
            abstractC2482a.mo13212a(this, new IOException("Url is Empty"));
            return;
        }
        try {
            aVar.m12454a(this.f8568f);
            m13247a(aVar);
            this.f8565c.mo12316a(aVar.m12449a().m12457b()).mo12311a(new InterfaceC2332c() { // from class: com.bytedance.sdk.component.f.b.a.1
                @Override // com.bytedance.sdk.component.p173b.p174a.InterfaceC2332c
                /* renamed from: a */
                public void mo10147a(InterfaceC2322b interfaceC2322b, IOException iOException) {
                    AbstractC2482a abstractC2482a2 = abstractC2482a;
                    if (abstractC2482a2 != null) {
                        abstractC2482a2.mo13212a(C2484a.this, iOException);
                    }
                    C2484a.this.m13234c();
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
                @Override // com.bytedance.sdk.component.p173b.p174a.InterfaceC2332c
                /* renamed from: a */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void mo10146a(com.bytedance.sdk.component.p173b.p174a.InterfaceC2322b r29, com.bytedance.sdk.component.p173b.p174a.AbstractC2344o r30) throws java.io.IOException {
                    /*
                        Method dump skipped, instructions count: 690
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.p206f.p208b.C2484a.AnonymousClass1.mo10146a(com.bytedance.sdk.component.b.a.b, com.bytedance.sdk.component.b.a.o):void");
                }
            });
        } catch (IllegalArgumentException unused) {
            abstractC2482a.mo13212a(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.p206f.C2483b m13239a() {
        /*
            Method dump skipped, instructions count: 747
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.p206f.p208b.C2484a.m13239a():com.bytedance.sdk.component.f.b");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static boolean m13236e(Map<String, String> map) {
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
    /* renamed from: f */
    public static long m13237f(Map<String, String> map) {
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
    /* renamed from: g */
    public static boolean m13238g(Map<String, String> map) {
        return TextUtils.equals(map.get(HttpHeaders.CONTENT_ENCODING), "gzip");
    }

    /* renamed from: a */
    protected void m13240a(long j2, long j3, AbstractC2482a abstractC2482a) {
        if (abstractC2482a != null) {
            abstractC2482a.m13210a(this, j2, j3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m13234c() {
        try {
            this.f8553a.delete();
        } catch (Throwable unused) {
        }
        try {
            this.f8554b.delete();
        } catch (Throwable unused2) {
        }
    }
}
