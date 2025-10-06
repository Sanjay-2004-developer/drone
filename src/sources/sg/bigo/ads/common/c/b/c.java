package sg.bigo.ads.common.c.b;

import android.database.Cursor;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.utils.j;

/* loaded from: classes4.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public long f18389a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f18390b;

    /* renamed from: c, reason: collision with root package name */
    public int f18391c;

    /* renamed from: d, reason: collision with root package name */
    public long f18392d;

    /* renamed from: e, reason: collision with root package name */
    public String f18393e;

    /* renamed from: f, reason: collision with root package name */
    public long f18394f;

    /* renamed from: g, reason: collision with root package name */
    public long f18395g;

    /* renamed from: h, reason: collision with root package name */
    public Map<String, String> f18396h;

    public c(Cursor cursor) {
        this.f18389a = -1L;
        this.f18390b = false;
        this.f18391c = 0;
        this.f18392d = 0L;
        this.f18393e = "";
        this.f18389a = cursor.getLong(cursor.getColumnIndex("_id"));
        try {
            this.f18396h = j.a(new JSONObject(cursor.getString(cursor.getColumnIndex("ad_data"))));
        } catch (JSONException unused) {
        }
        a(cursor.getString(cursor.getColumnIndex("tracker_imp")));
        b(cursor.getString(cursor.getColumnIndex("tracker_cli")));
        c(cursor.getString(cursor.getColumnIndex("tracker_nurl")));
        d(cursor.getString(cursor.getColumnIndex("tracker_lurl")));
        this.f18391c = cursor.getInt(cursor.getColumnIndex("tracker_type"));
        this.f18392d = cursor.getLong(cursor.getColumnIndex("last_retry_ts"));
        this.f18393e = cursor.getString(cursor.getColumnIndex(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS));
        this.f18394f = cursor.getLong(cursor.getColumnIndex("ctime"));
        this.f18395g = cursor.getLong(cursor.getColumnIndex("mtime"));
        this.f18390b = true;
    }

    public c(Map<String, String> map) {
        this.f18389a = -1L;
        this.f18390b = false;
        this.f18391c = 0;
        this.f18392d = 0L;
        this.f18393e = "";
        long currentTimeMillis = System.currentTimeMillis();
        this.f18396h = map;
        this.f18394f = currentTimeMillis;
        this.f18395g = currentTimeMillis;
    }

    public final String a() {
        Map<String, String> map = this.f18396h;
        if (map == null) {
            return "";
        }
        if ((map instanceof HashMap) && map != null) {
            map.remove(null);
            map.values().removeAll(Collections.singleton(null));
        }
        return new JSONObject(this.f18396h).toString();
    }

    protected abstract void a(String str);

    public abstract String b();

    protected abstract void b(String str);

    public abstract String c();

    protected abstract void c(String str);

    public abstract String d();

    protected abstract void d(String str);

    public abstract String e();

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != c.class) {
            return false;
        }
        long j2 = this.f18389a;
        return j2 >= 0 && j2 == ((c) obj).f18389a;
    }

    public long f() {
        return 0L;
    }

    public String toString() {
        return "mId = " + this.f18389a;
    }
}
