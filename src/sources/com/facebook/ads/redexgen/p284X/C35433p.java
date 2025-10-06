package com.facebook.ads.redexgen.p284X;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import okio.Utf8;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.3p */
/* loaded from: assets/audience_network.dex */
public final class C35433p implements InterfaceC4296Ge, InterfaceC4942RB {
    public static byte[] A0A;
    public static String[] A0B = {"5Oiv1GLvIq7zEHzIHOTPzi3kaYzi9CKu", "OYJ8Vha7o3AKqeq5fQgjy4YAYzCEKBrH", "4fHxCa0vWIAizdOtLSYViH6HX8wZM136", "7SeobKfCaIBp1RCtBr0PVzHsRPnznuT1", "fOxTiSwrZex6", "3vZIMeafrjOpHP1eiyT8MHuy7IIJRNdQ", "XI5vdZH0G6FndxBvW8fNBqRq2FpLqBJ1", "pJZH6qXQIaEu24ksEJ9XliOUqsc1pAkZ"};
    public final C37537S A00;
    public final InterfaceC37707j A01;
    public final InterfaceC4912Qh A02;
    public final InterfaceC4943RC A03;
    public final C4951RK A04;
    public final InterfaceC4952RL A05;
    public final String A06;
    public final Map<EnumC4938R7, C4303Gl> A09 = new HashMap();
    public final Map<EnumC4938R7, C35684E> A08 = new HashMap();
    public final List<InterfaceC4956RP> A07 = new ArrayList();

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0A, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 17);
        }
        return new String(copyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A04() throws Throwable {
        Map<InterfaceC4937R6, EnumC4959RS> hashMap = new HashMap<>();
        Map<InterfaceC4297Gf, EnumC4946RF> hashMap2 = new HashMap<>();
        Map<InterfaceC4297Gf, JSONObject> hashMap3 = new HashMap<>();
        Map<InterfaceC4297Gf, JSONObject> hashMap4 = new HashMap<>();
        synchronized (this) {
            for (InterfaceC4937R6 interfaceC4937R6 : this.A09.values()) {
                if (interfaceC4937R6.A90()) {
                    hashMap.put(interfaceC4937R6, EnumC4959RS.A04);
                } else {
                    hashMap.put(interfaceC4937R6, EnumC4959RS.A03);
                }
            }
            AtomicReference<JSONObject> atomicReference = new AtomicReference<>();
            AtomicReference<JSONObject> atomicReference2 = new AtomicReference<>();
            for (C35684E c35684e : this.A08.values()) {
                if (c35684e.A90()) {
                    if (c35684e.A07(atomicReference, atomicReference2)) {
                        hashMap2.put(c35684e, EnumC4946RF.A05);
                        hashMap3.put(c35684e, atomicReference.get());
                    } else {
                        hashMap2.put(c35684e, EnumC4946RF.A04);
                    }
                    hashMap4.put(c35684e, atomicReference2.get());
                }
            }
            Iterator<InterfaceC4956RP> it = this.A07.iterator();
            if (it.hasNext()) {
                it.next();
                throw new NullPointerException(A01(TTAdConstant.DEEPLINK_FALLBACK_CODE, 22, 80));
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference3 = new AtomicReference();
        AtomicReference atomicReference4 = new AtomicReference();
        JSONObject A03 = A03(hashMap, hashMap2, hashMap3, hashMap4);
        String.format(Locale.US, A01(Opcodes.NEWARRAY, 33, 55), this.A06, A03.toString(2));
        this.A02.ADq(this.A06, (A01(327, 8, 88) + URLEncoder.encode(A03.toString())).getBytes(), new C4275GI(this, atomicReference3, atomicReference4, countDownLatch));
        while (countDownLatch.getCount() > 0) {
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
            }
        }
        synchronized (this) {
            if (atomicReference4.get() != null) {
                throw ((Throwable) atomicReference4.get());
            }
            Set<InterfaceC4955RO> A02 = A02((JSONObject) atomicReference3.get());
            HashMap hashMap5 = new HashMap();
            HashMap hashMap6 = new HashMap();
            Iterator<InterfaceC4955RO> it2 = A02.iterator();
            while (it2.hasNext()) {
                it2.next().A3V(hashMap5, hashMap6);
            }
            this.A03.A5g(A00((JSONObject) atomicReference3.get()));
            Iterator<InterfaceC4956RP> it3 = this.A07.iterator();
            if (it3.hasNext()) {
                it3.next();
                throw new NullPointerException(A01(381, 23, 105));
            }
        }
    }

    public static void A05() {
        A0A = new byte[]{101, -82, -72, 101, -73, -86, -72, -71, -73, -82, -88, -71, -86, -87, 115, 101, -104, -80, -82, -75, -75, -82, -77, -84, 101, -72, -66, -77, -88, -48, -1, -1, -81, -8, -3, -81, -15, -16, -14, -6, -10, 1, -2, 4, -3, -13, -67, -54, -24, -11, -11, -10, -5, -89, -22, -7, -20, -24, -5, -20, -89, -6, -20, -7, -3, -20, -7, -89, -23, -4, -11, -21, -13, -20, -89, -2, -16, -5, -17, -89, -11, -10, -11, -76, -6, -20, -7, -3, -20, -7, -89, -10, -2, -11, -20, -21, -89, -23, -4, -11, -21, -13, -20, -89, -48, -53, -85, -56, -37, -56, -121, -41, -39, -42, -54, -52, -38, -38, -48, -43, -50, -121, -42, -41, -37, -48, -42, -43, -121, -49, -12, -4, -25, -14, -17, -22, -90, -8, -21, -20, -8, -21, -7, -18, -90, -6, -17, -13, -21, -64, -90, -85, -22, -79, -56, -38, -125, -42, -56, -43, -39, -56, -43, -112, -46, -38, -47, -56, -57, -125, -59, -40, -47, -57, -49, -56, -125, -58, -43, -56, -60, -41, -56, -57, -99, -125, -120, -42, -101, -63, -74, -85, -80, -70, -73, -74, -79, -62, -87, -68, -79, -73, -74, 104, -70, -83, -71, -67, -83, -69, -68, 104, -68, -73, 104, 109, -69, -126, 82, 109, -69, -88, -50, -61, -72, -67, -57, -60, -61, -66, -49, -74, -55, -66, -60, -61, 117, -57, -70, -56, -59, -60, -61, -56, -70, -113, 95, 122, -56, 114, -104, -115, -126, -121, -111, -114, -115, -120, -103, Byte.MIN_VALUE, -109, -120, -114, -115, Utf8.REPLACEMENT_BYTE, -111, -108, -115, Utf8.REPLACEMENT_BYTE, -123, Byte.MIN_VALUE, -120, -117, -124, -125, 90, Utf8.REPLACEMENT_BYTE, -123, -114, -111, -126, -120, -115, -122, Utf8.REPLACEMENT_BYTE, -120, -115, Utf8.REPLACEMENT_BYTE, 68, -125, Utf8.REPLACEMENT_BYTE, -110, -124, -126, -114, -115, -125, -110, -103, -84, -91, -101, -93, -100, -86, -107, -95, -96, -90, -105, -86, -90, -122, -125, -106, -125, -89, -86, -81, -88, -90, -77, -79, -77, -86, -81, -75, -39, -54, -30, -43, -40, -54, -51, -90, -45, -58, -57, -45, -58, -44, -55, -40, -53, -41, -37, -53, -39, -38, -34, -47, -33, -36, -37, -38, -33, -47, -59, -73, -60, -56, -73, -60, -95, -55, -64, -73, -74, -108, -57, -64, -74, -66, -73, -107, -60, -73, -77, -58, -73, -74, -19, -13, -24, -35, -30, -20, -23, -24, -29, -12, -37, -18, -29, -23, -24, -64, -29, -24, -29, -19, -30, -33, -34, -44, -38, -49, -60, -55, -45, -48, -49, -54, -37, -62, -43, -54, -48, -49, -76, -43, -62, -45, -43, -58, -59, -73, -92, -75, -86, -88, -73, -94, -75, -88, -87, -75, -88, -74, -85, -94, -74};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private synchronized void A08(Throwable th) {
        Iterator<InterfaceC4956RP> it = this.A07.iterator();
        if (it.hasNext()) {
            it.next();
            new HashMap();
            new HashMap();
            throw new NullPointerException(A01(381, 23, 105));
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4296Ge
    public final synchronized InterfaceC4937R6 A4e(EnumC4938R7 enumC4938R7) {
        if (enumC4938R7.A02() != EnumC4940R9.A03) {
            throw new IllegalArgumentException(A01(47, 59, 118));
        }
        if (this.A09.containsKey(enumC4938R7)) {
            return this.A09.get(enumC4938R7);
        }
        C4303Gl c4303Gl = new C4303Gl(enumC4938R7);
        this.A09.put(enumC4938R7, c4303Gl);
        Iterator<InterfaceC4956RP> it = this.A07.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A01(357, 24, 65));
        }
        String.format(Locale.US, A01(153, 35, 82), enumC4938R7);
        return c4303Gl;
    }

    static {
        A05();
    }

    public C35433p(C37537S c37537s, InterfaceC37707j interfaceC37707j, InterfaceC4912Qh interfaceC4912Qh, String str, InterfaceC4952RL interfaceC4952RL, C4951RK c4951rk, InterfaceC4941RA interfaceC4941RA) {
        this.A00 = c37537s;
        this.A01 = interfaceC37707j;
        this.A02 = interfaceC4912Qh;
        this.A06 = str;
        this.A05 = interfaceC4952RL;
        this.A04 = c4951rk;
        this.A03 = interfaceC4941RA.A4S(this);
    }

    public static int A00(JSONObject jSONObject) throws JSONException {
        int i2 = jSONObject.getJSONObject(A01(335, 7, 80)).getInt(A01(426, 16, 50));
        if (i2 > 0) {
            return i2;
        }
        throw new JSONException(String.format(Locale.US, A01(129, 24, 117), Integer.valueOf(i2)));
    }

    private Set<InterfaceC4955RO> A02(JSONObject jSONObject) throws JSONException {
        HashSet hashSet = new HashSet();
        JSONObject jSONObject2 = jSONObject.getJSONObject(A01(349, 8, 91));
        JSONObject jSONObject3 = jSONObject.getJSONObject(A01(298, 7, 38));
        for (final C4303Gl c4303Gl : this.A09.values()) {
            switch (C4954RN.A01[EnumC4960RT.A00(jSONObject2.getString(c4303Gl.A73().A03())).ordinal()]) {
                case 1:
                    final JSONObject data = jSONObject3.getJSONObject(c4303Gl.A73().A03()).getJSONObject(A01(312, 4, 17));
                    final JSONObject responseObject = jSONObject3.getJSONObject(c4303Gl.A73().A03()).optJSONObject(A01(316, 11, 48));
                    hashSet.add(new AbstractC4261G3(c4303Gl, data, responseObject) { // from class: com.facebook.ads.redexgen.X.3u
                        public final JSONObject A00;
                        public final JSONObject A01;

                        {
                            EnumC4960RT enumC4960RT = EnumC4960RT.A03;
                            this.A00 = data;
                            this.A01 = responseObject;
                        }

                        @Override // com.facebook.ads.redexgen.p284X.AbstractC4261G3, com.facebook.ads.redexgen.p284X.InterfaceC4955RO
                        public final void A3V(Map<InterfaceC4937R6, EnumC4960RT> map, Map<InterfaceC4297Gf, EnumC4947RG> map2) {
                            super.A00.A05(this.A00, this.A01);
                            super.A3V(map, map2);
                        }
                    });
                    break;
                case 2:
                    hashSet.add(new AbstractC4261G3(c4303Gl) { // from class: com.facebook.ads.redexgen.X.3t
                        {
                            EnumC4960RT enumC4960RT = EnumC4960RT.A04;
                        }
                    });
                    break;
                default:
                    throw new AssertionError();
            }
        }
        for (final C35684E c35684e : this.A08.values()) {
            switch (C4954RN.A00[EnumC4947RG.A00(jSONObject2.getString(c35684e.A73().A03())).ordinal()]) {
                case 1:
                    hashSet.add(new AbstractC4271GD(c35684e) { // from class: com.facebook.ads.redexgen.X.3v
                        {
                            EnumC4947RG enumC4947RG = EnumC4947RG.A04;
                        }
                    });
                    break;
                case 2:
                    hashSet.add(new AbstractC4271GD(c35684e) { // from class: com.facebook.ads.redexgen.X.3s
                        {
                            EnumC4947RG enumC4947RG = EnumC4947RG.A05;
                        }

                        @Override // com.facebook.ads.redexgen.p284X.AbstractC4271GD, com.facebook.ads.redexgen.p284X.InterfaceC4955RO
                        public final void A3V(Map<InterfaceC4937R6, EnumC4960RT> map, Map<InterfaceC4297Gf, EnumC4947RG> map2) {
                            this.A01.A06();
                            super.A3V(map, map2);
                        }
                    });
                    break;
                default:
                    throw new AssertionError();
            }
        }
        return hashSet;
    }

    private JSONObject A03(Map<InterfaceC4937R6, EnumC4959RS> map, Map<InterfaceC4297Gf, EnumC4946RF> map2, Map<InterfaceC4297Gf, JSONObject> map3, Map<InterfaceC4297Gf, JSONObject> map4) throws JSONException {
        String A01;
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<InterfaceC4937R6, EnumC4959RS> entry : map.entrySet()) {
            jSONObject.put(entry.getKey().A73().A03(), entry.getValue().A02());
        }
        for (Map.Entry<InterfaceC4297Gf, EnumC4946RF> entry2 : map2.entrySet()) {
            jSONObject.put(entry2.getKey().A73().A03(), entry2.getValue().A02());
        }
        JSONObject bundleData = new JSONObject();
        Iterator<Map.Entry<InterfaceC4937R6, EnumC4959RS>> it = map.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            A01 = A01(316, 11, 48);
            if (!hasNext) {
                break;
            }
            Map.Entry<InterfaceC4937R6, EnumC4959RS> next = it.next();
            if (next.getValue() == EnumC4959RS.A04) {
                JSONObject bundles = new JSONObject();
                InterfaceC4937R6 key = next.getKey();
                bundleData.put(key.A73().A03(), bundles);
                if (next.getKey().A73().A04()) {
                    JSONObject request = key.A6y();
                    bundles.put(A01, request);
                } else {
                    bundles.put(A01, JSONObject.NULL);
                }
                bundleData.put(key.A73().A03(), bundles);
            }
        }
        for (Map.Entry<InterfaceC4297Gf, EnumC4946RF> entry3 : map2.entrySet()) {
            JSONObject jSONObject2 = new JSONObject();
            InterfaceC4297Gf key2 = entry3.getKey();
            JSONObject request2 = map4.get(entry3.getKey());
            jSONObject2.put(A01, request2);
            if (entry3.getValue() == EnumC4946RF.A05) {
                String A012 = A01(312, 4, 17);
                JSONObject request3 = map3.get(key2);
                jSONObject2.put(A012, request3);
                bundleData.put(key2.A73().A03(), jSONObject2);
            } else {
                String A03 = key2.A73().A03();
                String[] strArr = A0B;
                if (strArr[1].charAt(20) == strArr[6].charAt(20)) {
                    throw new RuntimeException();
                }
                A0B[5] = "j6hI8A69HBwx3QyEu85lNgwu8aXeWQ7U";
                bundleData.put(A03, jSONObject2);
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        for (Map.Entry<String, String> entry4 : this.A05.A6p().entrySet()) {
            if (entry4.getValue() != null) {
                jSONObject3.put(entry4.getKey(), entry4.getValue());
            }
        }
        JSONObject syncRequest = new JSONObject();
        syncRequest.put(A01(342, 7, 85), jSONObject);
        syncRequest.put(A01(298, 7, 38), bundleData);
        syncRequest.put(A01(305, 7, 33), jSONObject3);
        return syncRequest;
    }

    public static void A06(String str, AtomicReference<JSONObject> atomicReference, AtomicReference<Throwable> atomicReference2) {
        String.format(Locale.US, A01(221, 28, 68), str);
        try {
            atomicReference.set((JSONObject) new JSONTokener(str).nextValue());
        } catch (ClassCastException | JSONException e2) {
            atomicReference2.set(e2);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4296Ge, com.facebook.ads.redexgen.p284X.InterfaceC37597Y
    public final void A5i() {
        this.A03.A5h();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4942RB
    public final void AEp() {
        if (this.A01.A92()) {
            String str = A01(106, 23, 86) + this.A01.A6c().A07() + A01(0, 29, 52);
            A08(new C4958RR());
            return;
        }
        try {
            if (!C4403IP.A1d(this.A00) || this.A00.A03().A8t()) {
                A04();
                return;
            }
            throw new IllegalStateException(A01(29, 18, 126));
        } catch (Throwable th) {
            Locale locale = Locale.US;
            Object[] objArr = new Object[1];
            Integer valueOf = Integer.valueOf(this.A04.A01());
            if (A0B[5].charAt(3) != 'I') {
                Throwable t = new RuntimeException();
                throw t;
            }
            String[] strArr = A0B;
            strArr[2] = "JEtZyGAVdUTB5WRsJGoBqRot3n7K2sjz";
            strArr[3] = "em0I48mZsoEuthzWerVnjSUWeJS3cW5z";
            objArr[0] = valueOf;
            String.format(locale, A01(249, 49, 14), objArr);
            A08(th);
            this.A03.A5g(this.A04.A01());
        }
    }
}
