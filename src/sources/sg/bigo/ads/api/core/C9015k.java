package sg.bigo.ads.api.core;

import android.os.Parcel;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import sg.bigo.ads.api.p454a.InterfaceC8997g;
import sg.bigo.ads.common.InterfaceC9038d;

/* renamed from: sg.bigo.ads.api.core.k */
/* loaded from: classes4.dex */
public final class C9015k implements InterfaceC8997g, InterfaceC9038d {

    /* renamed from: a */
    public long f26081a = 0;

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        parcel.writeLong(this.f26081a);
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8997g
    /* renamed from: a */
    public final boolean mo30001a(int i2) {
        return (this.f26081a & ((long) (1 << i2))) != 0;
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        this.f26081a = parcel.readLong();
    }

    public final String toString() {
        return "{value=" + this.f26081a + AbstractJsonLexerKt.END_OBJ;
    }
}
