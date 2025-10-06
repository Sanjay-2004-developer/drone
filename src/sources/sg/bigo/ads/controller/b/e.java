package sg.bigo.ads.controller.b;

import android.os.Parcel;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import sg.bigo.ads.common.i;

/* loaded from: classes4.dex */
public final class e implements sg.bigo.ads.api.a.h, sg.bigo.ads.common.d {

    /* renamed from: a, reason: collision with root package name */
    boolean f18944a = true;

    /* renamed from: b, reason: collision with root package name */
    boolean f18945b = false;

    /* renamed from: c, reason: collision with root package name */
    int f18946c = 0;

    @Override // sg.bigo.ads.common.d
    public final void a(Parcel parcel) {
        i.a(parcel, this.f18944a);
        i.a(parcel, this.f18945b);
        parcel.writeInt(this.f18946c);
    }

    @Override // sg.bigo.ads.api.a.h
    public final boolean a() {
        return this.f18944a;
    }

    @Override // sg.bigo.ads.common.d
    public final void b(Parcel parcel) {
        this.f18944a = i.b(parcel, true);
        this.f18944a = i.b(parcel, false);
        this.f18946c = i.a(parcel, 0);
    }

    @Override // sg.bigo.ads.api.a.h
    public final boolean b() {
        return this.f18945b;
    }

    @Override // sg.bigo.ads.api.a.h
    public final int c() {
        return this.f18946c;
    }

    public final String toString() {
        return "{isNativeVideoClickable=" + this.f18944a + ", isNativeVideoClickable=" + this.f18944a + ", clickTriggerType=" + this.f18946c + AbstractJsonLexerKt.END_OBJ;
    }
}
