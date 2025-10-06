package sg.bigo.ads.common;

import android.os.Parcel;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import sg.bigo.ads.common.utils.C9133r;

/* renamed from: sg.bigo.ads.common.a */
/* loaded from: classes4.dex */
public final class C9022a implements InterfaceC9038d {

    /* renamed from: a */
    public static final C9022a f26095a = new C9022a();

    /* renamed from: b */
    public String f26096b;

    /* renamed from: c */
    public boolean f26097c;

    /* renamed from: d */
    private long f26098d;

    private C9022a() {
        this.f26096b = "";
        this.f26097c = true;
    }

    public C9022a(Parcel parcel) {
        mo29442b(parcel);
    }

    public C9022a(String str, boolean z) {
        this.f26096b = str;
        this.f26097c = z;
        this.f26098d = C9133r.m30800b();
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        parcel.writeString(this.f26096b);
        parcel.writeInt(this.f26097c ? 1 : 0);
        parcel.writeLong(this.f26098d);
    }

    /* renamed from: a */
    public final boolean m30243a() {
        return Math.abs(C9133r.m30800b() - this.f26098d) > TimeUnit.DAYS.toMillis(1L);
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        this.f26096b = parcel.readString();
        this.f26097c = parcel.readInt() != 0;
        this.f26098d = parcel.readLong();
    }

    public final String toString() {
        return "{advertisingId='" + this.f26096b + "', isLimitAdTrackingEnabled=" + this.f26097c + ", lastUpdateTime=" + this.f26098d + AbstractJsonLexerKt.END_OBJ;
    }
}
