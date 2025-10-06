package sg.bigo.ads.core.p492a;

import android.content.Context;
import android.os.Build;
import android.os.Parcel;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import sg.bigo.ads.common.AbstractC9028c;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.utils.C9118c;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.core.a.i */
/* loaded from: classes4.dex */
public final class C9228i extends AbstractC9028c {

    /* renamed from: a */
    long f27188a;

    /* renamed from: e */
    private final String f27189e;

    /* renamed from: f */
    private int f27190f;

    /* renamed from: g */
    private String f27191g;

    /* renamed from: h */
    private String f27192h;

    /* renamed from: i */
    private final InterfaceC9053e f27193i;

    public C9228i(Context context, InterfaceC9053e interfaceC9053e) {
        this(context, interfaceC9053e, "bigoad_report.dat");
    }

    public C9228i(Context context, InterfaceC9053e interfaceC9053e, String str) {
        super(context);
        this.f27192h = "";
        this.f27193i = interfaceC9053e;
        this.f27189e = str;
        m30262p();
    }

    /* renamed from: f */
    private void m31018f() {
        this.f27190f = 0;
        this.f27191g = m31019g();
    }

    /* renamed from: g */
    private String m31019g() {
        if (!C9132q.m30789a((CharSequence) this.f27192h)) {
            return this.f27192h;
        }
        byte[] bArr = new byte[16];
        InterfaceC9053e interfaceC9053e = this.f27193i;
        int hashCode = (interfaceC9053e == null ? C9118c.m30707a(this.f26127b) : interfaceC9053e.mo30407c()).hashCode();
        bArr[0] = (byte) ((hashCode & ViewCompat.MEASURED_STATE_MASK) >> 24);
        bArr[1] = (byte) ((hashCode & 16711680) >> 16);
        bArr[2] = (byte) ((hashCode & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
        bArr[3] = (byte) (hashCode & 255);
        String str = Build.VERSION.RELEASE;
        int hashCode2 = (str != null ? str.hashCode() : 0) << 1;
        bArr[4] = (byte) ((hashCode2 & ViewCompat.MEASURED_STATE_MASK) >> 24);
        bArr[5] = (byte) ((hashCode2 & 16711680) >> 16);
        bArr[6] = (byte) ((hashCode2 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
        bArr[7] = (byte) (hashCode2 & 255);
        int i2 = ~hashCode;
        bArr[8] = (byte) (((-16777216) & i2) >> 24);
        bArr[9] = (byte) ((i2 & 16711680) >> 16);
        bArr[10] = (byte) ((i2 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
        bArr[11] = (byte) (i2 & 255);
        bArr[12] = 0;
        bArr[13] = 2;
        bArr[14] = 114;
        bArr[15] = -104;
        String m30788a = C9132q.m30788a(bArr);
        this.f27192h = m30788a;
        return m30788a;
    }

    @Override // sg.bigo.ads.common.AbstractC9028c
    /* renamed from: a */
    public final String mo29439a() {
        return this.f27189e;
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        parcel.writeLong(this.f27188a);
        parcel.writeInt(this.f27190f);
        parcel.writeString(this.f27191g);
    }

    /* renamed from: a */
    public final boolean m31020a(int i2, String str) {
        return m31021a(this.f27188a, i2, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029 A[Catch: all -> 0x0012, TRY_LEAVE, TryCatch #0 {all -> 0x0012, blocks: (B:22:0x0008, B:24:0x000e, B:6:0x0017, B:8:0x001b, B:10:0x0021, B:12:0x0029), top: B:21:0x0008 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean m31021a(long r7, int r9, java.lang.String r10) {
        /*
            r6 = this;
            monitor-enter(r6)
            r0 = 1
            r1 = 0
            int r3 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r3 <= 0) goto L14
            long r3 = r6.f27188a     // Catch: java.lang.Throwable -> L12
            int r5 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r5 == 0) goto L14
            r6.f27188a = r7     // Catch: java.lang.Throwable -> L12
            r7 = 1
            goto L15
        L12:
            r7 = move-exception
            goto L2d
        L14:
            r7 = 0
        L15:
            if (r9 <= 0) goto L26
            int r8 = r6.f27190f     // Catch: java.lang.Throwable -> L12
            if (r8 == r9) goto L26
            boolean r8 = sg.bigo.ads.common.utils.C9132q.m30789a(r10)     // Catch: java.lang.Throwable -> L12
            if (r8 != 0) goto L26
            r6.f27190f = r9     // Catch: java.lang.Throwable -> L12
            r6.f27191g = r10     // Catch: java.lang.Throwable -> L12
            goto L27
        L26:
            r0 = r7
        L27:
            if (r0 == 0) goto L2f
            r6.m30260a(r1)     // Catch: java.lang.Throwable -> L12
            goto L2f
        L2d:
            monitor-exit(r6)
            throw r7
        L2f:
            monitor-exit(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.p492a.C9228i.m31021a(long, int, java.lang.String):boolean");
    }

    @Override // sg.bigo.ads.common.AbstractC9028c
    /* renamed from: b */
    public final String mo29441b() {
        return "AppCheckReport";
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        this.f27188a = parcel.readLong();
        this.f27190f = parcel.readInt();
        this.f27191g = parcel.readString();
    }

    /* renamed from: c */
    public final int m31022c() {
        if (C9132q.m30789a((CharSequence) this.f27191g)) {
            m31018f();
        }
        return this.f27190f;
    }

    /* renamed from: d */
    public final String m31023d() {
        if (C9132q.m30789a((CharSequence) this.f27191g)) {
            m31018f();
        }
        return this.f27191g;
    }

    /* renamed from: e */
    public final void m31024e() {
        if (this.f27190f != 0) {
            this.f27190f = 0;
            this.f27191g = "";
            m30260a(0L);
        }
    }

    public final String toString() {
        return "AppListData{mTimestamp=" + this.f27188a + ", mCurIndex=" + this.f27190f + ", mCurKey='" + this.f27191g + "'}";
    }
}
