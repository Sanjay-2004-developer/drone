package sg.bigo.ads.core.player.p511a;

import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import sg.bigo.ads.common.C9068h;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.core.player.a.b */
/* loaded from: classes4.dex */
final class C9333b {

    /* renamed from: d */
    private static final Pattern f27804d = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");

    /* renamed from: e */
    private static final Pattern f27805e = Pattern.compile("GET /(.*) HTTP");

    /* renamed from: a */
    public final String f27806a;

    /* renamed from: b */
    public final long f27807b;

    /* renamed from: c */
    public final boolean f27808c;

    private C9333b(String str) {
        C9068h.m30476a(str);
        Matcher matcher = f27804d.matcher(str);
        long parseLong = matcher.find() ? Long.parseLong(matcher.group(1)) : -1L;
        this.f27807b = Math.max(0L, parseLong);
        this.f27808c = parseLong >= 0;
        Matcher matcher2 = f27805e.matcher(str);
        this.f27806a = matcher2.find() ? matcher2.group(1) : new String();
    }

    /* renamed from: a */
    public static C9333b m31527a(InputStream inputStream) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, C7963C.UTF8_NAME));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (TextUtils.isEmpty(readLine)) {
                    C9080a.m30531a(0, 3, "ProxyCache", "GetRequest stringRequest=" + sb.toString());
                    return new C9333b(sb.toString());
                }
                sb.append(readLine);
                sb.append('\n');
            }
        } catch (IOException e2) {
            C9080a.m30532a(0, "ProxyCache", "GetRequest#read, error message is : " + e2.toString());
            return null;
        }
    }

    public final String toString() {
        return "GetRequest{rangeOffset=" + this.f27807b + ", partial=" + this.f27808c + ", uri='" + this.f27806a + "'}";
    }
}
