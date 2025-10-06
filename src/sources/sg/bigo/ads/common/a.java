package sg.bigo.ads.common;

import android.os.Parcel;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import sg.bigo.ads.common.utils.r;

/* loaded from: classes4.dex */
public final class a implements d {

    /* renamed from: a, reason: collision with root package name */
    public static final a f18323a = new a();

    /* renamed from: b, reason: collision with root package name */
    public String f18324b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f18325c;

    /* renamed from: d, reason: collision with root package name */
    private long f18326d;

    private a() {
        this.f18324b = "";
        this.f18325c = true;
    }

    public a(Parcel parcel) {
        b(parcel);
    }

    public a(String str, boolean z) {
        this.f18324b = str;
        this.f18325c = z;
        this.f18326d = r.b();
    }

    @Override // sg.bigo.ads.common.d
    public final void a(Parcel parcel) {
        parcel.writeString(this.f18324b);
        parcel.writeInt(this.f18325c ? 1 : 0);
        parcel.writeLong(this.f18326d);
    }

    public final boolean a() {
        return Math.abs(r.b() - this.f18326d) > TimeUnit.DAYS.toMillis(1L);
    }

    @Override // sg.bigo.ads.common.d
    public final void b(Parcel parcel) {
        this.f18324b = parcel.readString();
        this.f18325c = parcel.readInt() != 0;
        this.f18326d = parcel.readLong();
    }

    public final String toString() {
        return "{advertisingId='" + this.f18324b + "', isLimitAdTrackingEnabled=" + this.f18325c + ", lastUpdateTime=" + this.f18326d + AbstractJsonLexerKt.END_OBJ;
    }
}
