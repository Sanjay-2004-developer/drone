package com.bytedance.sdk.openadsdk.p216a;

import com.bytedance.sdk.component.utils.C2522f;
import com.bytedance.sdk.component.utils.C2528l;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: LruDiskFile.java */
/* renamed from: com.bytedance.sdk.openadsdk.a.a */
/* loaded from: classes2.dex */
public abstract class AbstractC2563a {

    /* renamed from: a */
    private final ExecutorService f8879a = Executors.newSingleThreadExecutor();

    /* renamed from: a */
    protected abstract void mo13670a(List<File> list);

    /* renamed from: a */
    protected abstract boolean mo13671a(long j2, int i2);

    /* renamed from: a */
    protected abstract boolean mo13672a(File file, long j2, int i2);

    /* renamed from: a */
    public void m13669a(File file) throws IOException {
        this.f8879a.submit(new a(file));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m13668b(File file) throws IOException {
        try {
            C2522f.m13451b(file);
        } catch (Throwable th) {
            C2528l.m13472a("LruDiskFile", "setLastModifiedNowError", th);
        }
        mo13670a(C2522f.m13449a(file.getParentFile()));
    }

    /* renamed from: b */
    long m13673b(List<File> list) {
        Iterator<File> it = list.iterator();
        long j2 = 0;
        while (it.hasNext()) {
            j2 += it.next().length();
        }
        return j2;
    }

    /* compiled from: LruDiskFile.java */
    /* renamed from: com.bytedance.sdk.openadsdk.a.a$a */
    private class a implements Callable<Void> {

        /* renamed from: b */
        private final File f8881b;

        private a(File file) {
            this.f8881b = file;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            AbstractC2563a.this.m13668b(this.f8881b);
            return null;
        }
    }
}
