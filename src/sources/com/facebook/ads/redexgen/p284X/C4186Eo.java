package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.p433io.encoding.Base64;

/* renamed from: com.facebook.ads.redexgen.X.Eo */
/* loaded from: assets/audience_network.dex */
public final class C4186Eo extends AbstractC5491a9 {
    public static byte[] A00;
    public static String[] A01 = {"d7tLiGkqyLa7cKOkED7RtvmpIXZH8d0b", "LmA4T64r6T9e", "1EBtOKlPck0twYp3ElEJQmg3d", "uhXcdOUibAChEZNBNQuPqKRIQ2", "Z", "LV0o53GlcsqgEYK9Pr4EwymnJShooL9b", "NLZosIPt4DzrQXhRsvqwWEHVFOTX5bDJ", "MQasnwh7q"};

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 52);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{77, 72, 12, 69, 95, 12, 66, 67, 88, 12, 94, 73, 77, 72, 85, 12, 67, 94, 12, 77, 64, 94, 73, 77, 72, 85, 12, 72, 69, 95, 92, 64, 77, 85, 73, 72, 56, 57, 48, Base64.padSymbol, 37};
    }

    static {
        A03();
    }

    public C4186Eo(C5371YA c5371ya, C34231r c34231r) {
        super(c5371ya, c34231r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> A01(long j2) {
        HashMap hashMap = new HashMap();
        hashMap.put(A00(36, 5, 104), String.valueOf(System.currentTimeMillis() - j2));
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05(List<String> trackingUrls, Map<String, String> extraData) {
        if (trackingUrls == null || trackingUrls.isEmpty()) {
            return;
        }
        Iterator<String> it = trackingUrls.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            String[] strArr = A01;
            if (strArr[2].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            A01[0] = "jDIZMq7wlAdnEmkEGDRuOyHBIh8qxobs";
            if (hasNext) {
                new AsyncTaskC4932R1(this.A0B, extraData).execute(it.next());
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5491a9
    public final void A0L() {
        C5525ah c5525ah = (C5525ah) this.A01;
        if (c5525ah.A0T()) {
            if (this.A06 != null) {
                this.A06.A0B(c5525ah);
                return;
            }
            return;
        }
        throw new IllegalStateException(A00(0, 36, 24));
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5491a9
    public final void A0N(InterfaceC33580o interfaceC33580o, C38028F c38028f, C38008D c38008d, C34241s c34241s) {
        C5525ah c5525ah = (C5525ah) interfaceC33580o;
        long currentTimeMillis = System.currentTimeMillis();
        C5487a5 c5487a5 = new C5487a5(this, c34241s, c5525ah, currentTimeMillis, c38008d);
        A0E().postDelayed(c5487a5, c38028f.A05().A05());
        c5525ah.A0L(this.A0B, new C5486a4(this, c5487a5, currentTimeMillis, c38008d), this.A08, c34241s, C5135UJ.A0K());
    }
}
