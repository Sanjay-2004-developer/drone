package sg.bigo.ads.core.a;

import android.content.Context;
import android.os.Build;
import android.os.Parcel;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class i extends sg.bigo.ads.common.c {

    /* renamed from: a, reason: collision with root package name */
    long f19324a;

    /* renamed from: e, reason: collision with root package name */
    private final String f19325e;

    /* renamed from: f, reason: collision with root package name */
    private int f19326f;

    /* renamed from: g, reason: collision with root package name */
    private String f19327g;

    /* renamed from: h, reason: collision with root package name */
    private String f19328h;

    /* renamed from: i, reason: collision with root package name */
    private final sg.bigo.ads.common.e f19329i;

    public i(Context context, sg.bigo.ads.common.e eVar) {
        this(context, eVar, "bigoad_report.dat");
    }

    public i(Context context, sg.bigo.ads.common.e eVar, String str) {
        super(context);
        this.f19328h = "";
        this.f19329i = eVar;
        this.f19325e = str;
        p();
    }

    private void f() {
        this.f19326f = 0;
        this.f19327g = g();
    }

    private String g() {
        if (!q.a((CharSequence) this.f19328h)) {
            return this.f19328h;
        }
        byte[] bArr = new byte[16];
        sg.bigo.ads.common.e eVar = this.f19329i;
        int hashCode = (eVar == null ? sg.bigo.ads.common.utils.c.a(this.f18355b) : eVar.c()).hashCode();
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
        String a2 = q.a(bArr);
        this.f19328h = a2;
        return a2;
    }

    @Override // sg.bigo.ads.common.c
    public final String a() {
        return this.f19325e;
    }

    @Override // sg.bigo.ads.common.d
    public final void a(Parcel parcel) {
        parcel.writeLong(this.f19324a);
        parcel.writeInt(this.f19326f);
        parcel.writeString(this.f19327g);
    }

    public final boolean a(int i2, String str) {
        return a(this.f19324a, i2, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029 A[Catch: all -> 0x0012, TRY_LEAVE, TryCatch #0 {all -> 0x0012, blocks: (B:22:0x0008, B:24:0x000e, B:6:0x0017, B:8:0x001b, B:10:0x0021, B:12:0x0029), top: B:21:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean a(long r7, int r9, java.lang.String r10) {
        /*
            r6 = this;
            monitor-enter(r6)
            r0 = 1
            r1 = 0
            int r3 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r3 <= 0) goto L14
            long r3 = r6.f19324a     // Catch: java.lang.Throwable -> L12
            int r5 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r5 == 0) goto L14
            r6.f19324a = r7     // Catch: java.lang.Throwable -> L12
            r7 = 1
            goto L15
        L12:
            r7 = move-exception
            goto L2d
        L14:
            r7 = 0
        L15:
            if (r9 <= 0) goto L26
            int r8 = r6.f19326f     // Catch: java.lang.Throwable -> L12
            if (r8 == r9) goto L26
            boolean r8 = sg.bigo.ads.common.utils.q.a(r10)     // Catch: java.lang.Throwable -> L12
            if (r8 != 0) goto L26
            r6.f19326f = r9     // Catch: java.lang.Throwable -> L12
            r6.f19327g = r10     // Catch: java.lang.Throwable -> L12
            goto L27
        L26:
            r0 = r7
        L27:
            if (r0 == 0) goto L2f
            r6.a(r1)     // Catch: java.lang.Throwable -> L12
            goto L2f
        L2d:
            monitor-exit(r6)
            throw r7
        L2f:
            monitor-exit(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.a.i.a(long, int, java.lang.String):boolean");
    }

    @Override // sg.bigo.ads.common.c
    public final String b() {
        return "AppCheckReport";
    }

    @Override // sg.bigo.ads.common.d
    public final void b(Parcel parcel) {
        this.f19324a = parcel.readLong();
        this.f19326f = parcel.readInt();
        this.f19327g = parcel.readString();
    }

    public final int c() {
        if (q.a((CharSequence) this.f19327g)) {
            f();
        }
        return this.f19326f;
    }

    public final String d() {
        if (q.a((CharSequence) this.f19327g)) {
            f();
        }
        return this.f19327g;
    }

    public final void e() {
        if (this.f19326f != 0) {
            this.f19326f = 0;
            this.f19327g = "";
            a(0L);
        }
    }

    public final String toString() {
        return "AppListData{mTimestamp=" + this.f19324a + ", mCurIndex=" + this.f19326f + ", mCurKey='" + this.f19327g + "'}";
    }
}
