package sg.bigo.ads.common.j;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.common.d;
import sg.bigo.ads.common.f.c;

/* loaded from: classes4.dex */
public final class b implements d {

    /* renamed from: a, reason: collision with root package name */
    public static final long f18578a = TimeUnit.HOURS.toMillis(1);

    /* renamed from: b, reason: collision with root package name */
    public boolean f18579b;

    /* renamed from: c, reason: collision with root package name */
    public double f18580c;

    /* renamed from: d, reason: collision with root package name */
    public double f18581d;

    /* renamed from: e, reason: collision with root package name */
    public String f18582e;

    /* renamed from: f, reason: collision with root package name */
    public String f18583f;

    /* renamed from: g, reason: collision with root package name */
    public String f18584g;

    /* renamed from: h, reason: collision with root package name */
    public long f18585h;

    /* renamed from: i, reason: collision with root package name */
    private final Context f18586i;

    /* renamed from: j, reason: collision with root package name */
    private final AtomicBoolean f18587j;

    /* renamed from: k, reason: collision with root package name */
    private Runnable f18588k;

    public b(Context context) {
        this(context, 0L);
    }

    b(Context context, long j2) {
        this.f18579b = false;
        this.f18587j = new AtomicBoolean(false);
        this.f18588k = new Runnable() { // from class: sg.bigo.ads.common.j.b.1
            @Override // java.lang.Runnable
            public final void run() {
                List<Address> list;
                try {
                    list = new Geocoder(b.this.f18586i, Locale.ENGLISH).getFromLocation(b.this.f18581d, b.this.f18580c, 1);
                } catch (IOException e2) {
                    sg.bigo.ads.common.k.a.a(0, HttpHeaders.LOCATION, "code io error, longitude=" + b.this.f18580c + ", latitude=" + b.this.f18581d + ", " + e2.getMessage());
                    list = null;
                }
                if (list == null || list.isEmpty()) {
                    sg.bigo.ads.common.k.a.a(0, HttpHeaders.LOCATION, "address is empty, longitude=" + b.this.f18580c + ", latitude=" + b.this.f18581d);
                } else {
                    Address address = list.get(0);
                    if (address != null) {
                        String locality = address.getLocality();
                        if (!TextUtils.isEmpty(locality)) {
                            b.this.f18584g = locality.toLowerCase(Locale.ENGLISH);
                        }
                        String adminArea = address.getAdminArea();
                        if (TextUtils.isEmpty(adminArea)) {
                            adminArea = address.getSubAdminArea();
                        }
                        if (!TextUtils.isEmpty(adminArea)) {
                            b.this.f18583f = adminArea.toLowerCase(Locale.ENGLISH);
                        }
                        String countryCode = address.getCountryCode();
                        if (!TextUtils.isEmpty(countryCode)) {
                            b.this.f18582e = countryCode.toLowerCase(Locale.ENGLISH);
                        }
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append(b.this);
                sg.bigo.ads.common.k.a.a(0, 3, HttpHeaders.LOCATION, sb.toString());
                b.this.f18587j.set(false);
            }
        };
        this.f18586i = context;
        this.f18585h = j2;
    }

    b(Context context, Location location) {
        this.f18579b = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f18587j = atomicBoolean;
        this.f18588k = new Runnable() { // from class: sg.bigo.ads.common.j.b.1
            @Override // java.lang.Runnable
            public final void run() {
                List<Address> list;
                try {
                    list = new Geocoder(b.this.f18586i, Locale.ENGLISH).getFromLocation(b.this.f18581d, b.this.f18580c, 1);
                } catch (IOException e2) {
                    sg.bigo.ads.common.k.a.a(0, HttpHeaders.LOCATION, "code io error, longitude=" + b.this.f18580c + ", latitude=" + b.this.f18581d + ", " + e2.getMessage());
                    list = null;
                }
                if (list == null || list.isEmpty()) {
                    sg.bigo.ads.common.k.a.a(0, HttpHeaders.LOCATION, "address is empty, longitude=" + b.this.f18580c + ", latitude=" + b.this.f18581d);
                } else {
                    Address address = list.get(0);
                    if (address != null) {
                        String locality = address.getLocality();
                        if (!TextUtils.isEmpty(locality)) {
                            b.this.f18584g = locality.toLowerCase(Locale.ENGLISH);
                        }
                        String adminArea = address.getAdminArea();
                        if (TextUtils.isEmpty(adminArea)) {
                            adminArea = address.getSubAdminArea();
                        }
                        if (!TextUtils.isEmpty(adminArea)) {
                            b.this.f18583f = adminArea.toLowerCase(Locale.ENGLISH);
                        }
                        String countryCode = address.getCountryCode();
                        if (!TextUtils.isEmpty(countryCode)) {
                            b.this.f18582e = countryCode.toLowerCase(Locale.ENGLISH);
                        }
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append(b.this);
                sg.bigo.ads.common.k.a.a(0, 3, HttpHeaders.LOCATION, sb.toString());
                b.this.f18587j.set(false);
            }
        };
        this.f18586i = context.getApplicationContext();
        this.f18585h = System.currentTimeMillis();
        this.f18580c = location.getLongitude();
        this.f18581d = location.getLatitude();
        if (!atomicBoolean.compareAndSet(false, true)) {
            c.a(this.f18588k);
        }
        c.a(1, this.f18588k);
    }

    public b(Context context, Parcel parcel) {
        this.f18579b = false;
        this.f18587j = new AtomicBoolean(false);
        this.f18588k = new Runnable() { // from class: sg.bigo.ads.common.j.b.1
            @Override // java.lang.Runnable
            public final void run() {
                List<Address> list;
                try {
                    list = new Geocoder(b.this.f18586i, Locale.ENGLISH).getFromLocation(b.this.f18581d, b.this.f18580c, 1);
                } catch (IOException e2) {
                    sg.bigo.ads.common.k.a.a(0, HttpHeaders.LOCATION, "code io error, longitude=" + b.this.f18580c + ", latitude=" + b.this.f18581d + ", " + e2.getMessage());
                    list = null;
                }
                if (list == null || list.isEmpty()) {
                    sg.bigo.ads.common.k.a.a(0, HttpHeaders.LOCATION, "address is empty, longitude=" + b.this.f18580c + ", latitude=" + b.this.f18581d);
                } else {
                    Address address = list.get(0);
                    if (address != null) {
                        String locality = address.getLocality();
                        if (!TextUtils.isEmpty(locality)) {
                            b.this.f18584g = locality.toLowerCase(Locale.ENGLISH);
                        }
                        String adminArea = address.getAdminArea();
                        if (TextUtils.isEmpty(adminArea)) {
                            adminArea = address.getSubAdminArea();
                        }
                        if (!TextUtils.isEmpty(adminArea)) {
                            b.this.f18583f = adminArea.toLowerCase(Locale.ENGLISH);
                        }
                        String countryCode = address.getCountryCode();
                        if (!TextUtils.isEmpty(countryCode)) {
                            b.this.f18582e = countryCode.toLowerCase(Locale.ENGLISH);
                        }
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append(b.this);
                sg.bigo.ads.common.k.a.a(0, 3, HttpHeaders.LOCATION, sb.toString());
                b.this.f18587j.set(false);
            }
        };
        this.f18586i = context;
        b(parcel);
    }

    @Override // sg.bigo.ads.common.d
    public final void a(Parcel parcel) {
        parcel.writeDouble(this.f18580c);
        parcel.writeDouble(this.f18581d);
        parcel.writeString(this.f18582e);
        parcel.writeString(this.f18583f);
        parcel.writeString(this.f18584g);
        parcel.writeLong(this.f18585h);
    }

    @Override // sg.bigo.ads.common.d
    public final void b(Parcel parcel) {
        this.f18580c = parcel.readDouble();
        this.f18581d = parcel.readDouble();
        this.f18582e = parcel.readString();
        this.f18583f = parcel.readString();
        this.f18584g = parcel.readString();
        this.f18585h = parcel.readLong();
    }

    public final String toString() {
        return "{longitude=" + this.f18580c + ", latitude=" + this.f18581d + ", countryCode='" + this.f18582e + "', state='" + this.f18583f + "', city='" + this.f18584g + "', updateTime='" + this.f18585h + "'}";
    }
}
