package sg.bigo.ads.api.core;

import android.os.Parcel;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes4.dex */
public final class k implements sg.bigo.ads.api.a.g, sg.bigo.ads.common.d {

    /* renamed from: a, reason: collision with root package name */
    public long f18309a = 0;

    @Override // sg.bigo.ads.common.d
    public final void a(Parcel parcel) {
        parcel.writeLong(this.f18309a);
    }

    @Override // sg.bigo.ads.api.a.g
    public final boolean a(int i2) {
        return (this.f18309a & ((long) (1 << i2))) != 0;
    }

    @Override // sg.bigo.ads.common.d
    public final void b(Parcel parcel) {
        this.f18309a = parcel.readLong();
    }

    public final String toString() {
        return "{value=" + this.f18309a + AbstractJsonLexerKt.END_OBJ;
    }
}
