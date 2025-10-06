package sg.bigo.ads.common.p471l;

import com.ironsource.sdk.constants.C7199b;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: sg.bigo.ads.common.l.f */
/* loaded from: classes4.dex */
public final class C9099f {

    /* renamed from: a */
    private static final Pattern f26420a = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: b */
    private static final Pattern f26421b = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: c */
    private final String f26422c;

    /* renamed from: d */
    private final String f26423d;

    /* renamed from: e */
    private final String f26424e;

    /* renamed from: f */
    private final String f26425f;

    private C9099f(String str, String str2, String str3, String str4) {
        this.f26422c = str;
        this.f26423d = str2;
        this.f26424e = str3;
        this.f26425f = str4;
    }

    /* renamed from: a */
    public static C9099f m30588a(String str) {
        Matcher matcher = f26420a.matcher(str);
        if (!matcher.lookingAt()) {
            return null;
        }
        String lowerCase = matcher.group(1).toLowerCase(Locale.US);
        String lowerCase2 = matcher.group(2).toLowerCase(Locale.US);
        Matcher matcher2 = f26421b.matcher(str);
        String str2 = null;
        for (int end = matcher.end(); end < str.length(); end = matcher2.end()) {
            matcher2.region(end, str.length());
            if (!matcher2.lookingAt()) {
                return null;
            }
            String group = matcher2.group(1);
            if (group != null && group.equalsIgnoreCase(C7199b.f17715K)) {
                String group2 = matcher2.group(2);
                if (group2 == null) {
                    group2 = matcher2.group(3);
                } else if (group2.startsWith("'") && group2.endsWith("'") && group2.length() > 2) {
                    group2 = group2.substring(1, group2.length() - 1);
                }
                if (str2 != null && !group2.equalsIgnoreCase(str2)) {
                    return null;
                }
                str2 = group2;
            }
        }
        return new C9099f(str, lowerCase, lowerCase2, str2);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C9099f) && ((C9099f) obj).f26422c.equals(this.f26422c);
    }

    public final int hashCode() {
        return this.f26422c.hashCode();
    }

    public final String toString() {
        return this.f26422c;
    }
}
