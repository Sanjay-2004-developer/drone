package sg.bigo.ads.api.p454a;

import android.os.Parcel;
import com.ironsource.mediationsdk.metadata.C7069a;
import sg.bigo.ads.common.InterfaceC9038d;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.api.a.b */
/* loaded from: classes4.dex */
public final class C8992b implements InterfaceC9038d {

    /* renamed from: a */
    public static final C8992b f26023a = new C8992b();

    /* renamed from: b */
    public static final InterfaceC9038d.a<C8992b> f26024b = new InterfaceC9038d.a<C8992b>() { // from class: sg.bigo.ads.api.a.b.1
        @Override // sg.bigo.ads.common.InterfaceC9038d.a
        /* renamed from: a */
        public final /* synthetic */ C8992b mo29980a() {
            return new C8992b((byte) 0);
        }
    };

    /* renamed from: c */
    private String f26025c;

    private C8992b() {
    }

    /* synthetic */ C8992b(byte b2) {
        this();
    }

    public C8992b(String str) {
        this.f26025c = str;
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        parcel.writeString(this.f26025c);
    }

    /* renamed from: a */
    public final boolean m29979a() {
        return "1".equalsIgnoreCase(this.f26025c) || C7069a.f16126e.equalsIgnoreCase(this.f26025c);
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        this.f26025c = parcel.readString();
    }

    public final String toString() {
        return C9132q.m30784a(this.f26025c);
    }
}
