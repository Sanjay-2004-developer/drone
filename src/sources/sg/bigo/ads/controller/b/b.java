package sg.bigo.ads.controller.b;

import android.os.Parcel;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class b implements sg.bigo.ads.api.a.c {

    /* renamed from: h, reason: collision with root package name */
    private static final int[][] f18916h = {new int[]{1, 2}, new int[]{3, 4}};

    /* renamed from: a, reason: collision with root package name */
    int f18917a = 0;

    /* renamed from: b, reason: collision with root package name */
    String f18918b = "";

    /* renamed from: c, reason: collision with root package name */
    String f18919c = "";

    /* renamed from: d, reason: collision with root package name */
    int f18920d = 0;

    /* renamed from: e, reason: collision with root package name */
    int f18921e = 0;

    /* renamed from: f, reason: collision with root package name */
    int f18922f = 0;

    /* renamed from: g, reason: collision with root package name */
    int f18923g = 0;

    @Override // sg.bigo.ads.api.a.c
    public final int a() {
        return this.f18917a;
    }

    @Override // sg.bigo.ads.api.a.c
    public final int a(int i2) {
        if (i2 == 1) {
            return this.f18923g;
        }
        if (i2 == 12) {
            return this.f18922f;
        }
        if (i2 == 3) {
            return this.f18920d;
        }
        if (i2 != 4) {
            return 0;
        }
        return this.f18921e;
    }

    @Override // sg.bigo.ads.common.d
    public final void a(Parcel parcel) {
        parcel.writeInt(this.f18917a);
        parcel.writeString(this.f18918b);
        parcel.writeString(this.f18919c);
        parcel.writeInt(this.f18920d);
        parcel.writeInt(this.f18921e);
        parcel.writeInt(this.f18922f);
        parcel.writeInt(this.f18923g);
    }

    @Override // sg.bigo.ads.api.a.c
    public final boolean a(String str, int i2) {
        int i3 = !q.a((CharSequence) this.f18918b) ? 1 : 0;
        int i4 = !q.a((CharSequence) this.f18919c) ? 1 : 0;
        if (a(i2) > 0) {
            int i5 = f18916h[i3][i4];
            if (i5 != 1) {
                if (i5 != 2) {
                    return i5 == 3 && q.a(this.f18918b.split(","), str);
                }
                if (!q.a(this.f18919c.split(","), str)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // sg.bigo.ads.common.d
    public final void b(Parcel parcel) {
        this.f18917a = parcel.readInt();
        this.f18918b = parcel.readString();
        this.f18919c = parcel.readString();
        this.f18920d = parcel.readInt();
        this.f18921e = parcel.readInt();
        this.f18922f = parcel.readInt();
        this.f18923g = parcel.readInt();
    }
}
