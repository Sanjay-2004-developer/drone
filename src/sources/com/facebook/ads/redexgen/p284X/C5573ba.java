package com.facebook.ads.redexgen.p284X;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.ba */
/* loaded from: assets/audience_network.dex */
public final class C5573ba {
    public InterfaceC5576bd A00;
    public InterfaceC5574bb A01;
    public C5561bO A02;
    public final InterfaceC5583bk A04;
    public final InterfaceC5575bc A05;
    public final LinkedHashMap<Integer, Runnable> A06 = new LinkedHashMap<>();
    public final InterfaceC5574bb A03 = new C4255Fx(this);

    public C5573ba(InterfaceC5583bk interfaceC5583bk, InterfaceC5575bc interfaceC5575bc) {
        this.A04 = interfaceC5583bk;
        this.A05 = interfaceC5575bc;
    }

    public static C5573ba A01() {
        return new C5573ba(new C4259G1(), null);
    }

    private void A03(AbstractC5577be abstractC5577be, InterfaceC5581bi interfaceC5581bi, InterfaceC4254Fw interfaceC4254Fw) {
        C5561bO A00 = C5561bO.A00(abstractC5577be, interfaceC5581bi, interfaceC4254Fw);
        this.A02 = A00;
        InterfaceC5576bd interfaceC5576bd = this.A00;
        if (interfaceC5576bd != null) {
            A00.A03(interfaceC5576bd);
        }
        this.A02.A04(this.A03);
    }

    public final void A04(View view) {
        C5561bO c5561bO = this.A02;
        if (c5561bO != null && view != null) {
            c5561bO.A01(view);
        }
    }

    public final void A05(View view, C5579bg c5579bg) {
        C5561bO c5561bO = this.A02;
        if (c5561bO != null && view != null && c5579bg != null) {
            c5561bO.A02(view, c5579bg);
        }
    }

    public final void A06(AbstractC5577be abstractC5577be, View view) {
        if (abstractC5577be != null && view != null) {
            C4256Fy c4256Fy = new C4256Fy(view, this.A04);
            final InterfaceC5575bc interfaceC5575bc = this.A05;
            A03(abstractC5577be, c4256Fy, new InterfaceC4254Fw(interfaceC5575bc) { // from class: com.facebook.ads.redexgen.X.3f
                public static byte[] A09;
                public static String[] A0A = {"okBgSYhQGmV0QyU32992deBLR6XrdaZQ", "E", "ZDdZ5rthnspWTI3gzSJHBR7aYCyAxUsq", "EsXM2pc2I6J3hYC1V9OQRTCtALa8wmqB", "DKA0ex9266tXplnV6PUb8C0vdYHWYjG4", "tBgdKBpc94v7LWesC8aTGIaQqZdJYwjy", "iZindrm9v6DBRttH7DMzAa7", "d9237vu9oQoOcpvZwewcjFUDz74P7MIA"};
                public static final String A0B;
                public long A00;
                public InterfaceC5576bd A01;
                public final InterfaceC5575bc A02;
                public final Map<String, C5565bS> A06 = new HashMap();
                public final C5566bT A04 = new C5566bT();
                public final C5566bT A03 = new C5566bT();
                public final List<Rect> A05 = new ArrayList(1);
                public final boolean A08 = false;
                public final boolean A07 = false;

                public static String A02(int i2, int i3, int i4) {
                    byte[] copyOfRange = Arrays.copyOfRange(A09, i2, i2 + i3);
                    for (int i5 = 0; i5 < copyOfRange.length; i5++) {
                        copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 91);
                    }
                    return new String(copyOfRange);
                }

                public static void A03() {
                    A09 = new byte[]{41, 21, 20, 14, 93, 11, 20, 24, 10, 13, 18, 20, 19, 9, 93, 21, 28, 14, 93, 19, 18, 9, 93, 31, 24, 24, 19, 93, 16, 24, 28, 14, 8, 15, 24, 25, 93, 18, 15, 93, 20, 14, 93, 28, 93, 26, 15, 18, 8, 13, 93, 10, 21, 20, 30, 21, 93, 10, 20, 17, 17, 93, 19, 24, 11, 24, 15, 93, 15, 24, 9, 8, 15, 19, 93, 28, 93, 16, 24, 28, 14, 8, 15, 24, 16, 24, 19, 9, 93, 14, 20, 19, 30, 24, 93, 20, 9, 90, 14, 93, 16, 28, 25, 24, 93, 8, 13, 93, 18, 27, 93, 14, 8, 31, 11, 20, 24, 10, 14, 93, 9, 21, 28, 9, 93, 30, 18, 8, 17, 25, 93, 31, 24, 93, 18, 27, 27, 14, 30, 15, 24, 24, 19, 118, 125, 111, 75, 123, 121, 118, Utf8.REPLACEMENT_BYTE, 36, Base64.padSymbol, Base64.padSymbol, 113, 39, 56, 52, 38, 113, 33, 35, 62, 33, 52, 35, 37, 40, 113, 55, 62, 35, 113, 35, 52, 60, 62, 39, 52, 53, 113, 56, 37, 52, 60, 113, 125, 97, 104, 122, 92, 107, 126, 97, 124, 122};
                }

                static {
                    A03();
                    A0B = C35333f.class.getSimpleName();
                }

                {
                    this.A02 = interfaceC5575bc;
                }

                public static Rect A00(C5565bS c5565bS) {
                    Rect rect;
                    Rect rect2;
                    Rect rect3;
                    Rect rect4;
                    Rect rect5;
                    if (c5565bS != null) {
                        rect = c5565bS.A02;
                        if (rect.top != Integer.MIN_VALUE) {
                            rect2 = c5565bS.A02;
                            if (rect2.left != Integer.MIN_VALUE) {
                                rect3 = c5565bS.A02;
                                String[] strArr = A0A;
                                if (strArr[1].length() == strArr[6].length()) {
                                    throw new RuntimeException();
                                }
                                String[] strArr2 = A0A;
                                strArr2[1] = "p";
                                strArr2[6] = "Kr6mbDoiLKwWSgNyXDF2oJW";
                                if (rect3.right != Integer.MIN_VALUE) {
                                    rect4 = c5565bS.A02;
                                    if (rect4.bottom != Integer.MIN_VALUE) {
                                        rect5 = c5565bS.A02;
                                        return rect5;
                                    }
                                }
                            }
                        }
                    }
                    throw new IllegalStateException(A02(0, Opcodes.D2L, 38));
                }

                private C5565bS A01(C5579bg c5579bg, Rect rect, Rect rect2) {
                    boolean A06;
                    Rect rect3;
                    List list;
                    C5565bS c5565bS = this.A06.get(c5579bg.A04);
                    A06 = this.A04.A06(c5579bg);
                    if (A06) {
                        if (c5565bS != null) {
                            c5565bS.A01 = EnumC5569bW.A04;
                        } else {
                            c5565bS = C5565bS.A03(this.A00);
                            this.A06.put(c5579bg.A04, c5565bS);
                        }
                    }
                    rect3 = c5565bS.A02;
                    rect3.set(rect2);
                    list = c5565bS.A03;
                    list.add(new Rect(rect));
                    return c5565bS;
                }

                private void A04(C5566bT c5566bT) {
                    Collection<C5579bg> A01;
                    List list;
                    A01 = c5566bT.A01();
                    for (C5579bg c5579bg : A01) {
                        C5565bS c5565bS = this.A06.get(c5579bg.A04);
                        if (c5565bS == null) {
                            if (this.A02 != null) {
                                String str = A02(150, 36, 10) + c5579bg.A04;
                                throw new NullPointerException(A02(Opcodes.INVOKEDYNAMIC, 10, 85));
                            }
                        } else {
                            c5565bS.A01 = EnumC5569bW.A03;
                            list = c5565bS.A03;
                            list.clear();
                            c5579bg.A03(this);
                            if (this.A08) {
                                Map<String, C5565bS> map = this.A06;
                                String[] strArr = A0A;
                                if (strArr[0].charAt(8) == strArr[2].charAt(8)) {
                                    throw new RuntimeException();
                                }
                                String[] strArr2 = A0A;
                                strArr2[0] = "dCpYPRypiVOHB4OlkAqBqk8EySqTLE1k";
                                strArr2[2] = "r3sjB169HJX8vOmMpko73ANLsggTEmi2";
                                map.remove(c5565bS);
                            } else {
                                continue;
                            }
                        }
                    }
                }

                private void A05(C5566bT c5566bT) {
                    Collection A00;
                    A00 = c5566bT.A00();
                    Iterator it = A00.iterator();
                    while (it.hasNext()) {
                        ((C5579bg) it.next()).A03(this);
                    }
                }

                @Override // com.facebook.ads.redexgen.p284X.InterfaceC4254Fw
                public final void A3R(C5579bg c5579bg, Rect rect, Rect rect2) {
                    boolean A06;
                    List list;
                    Rect rect3;
                    List list2;
                    A01(c5579bg, rect, rect2);
                    C5579bg c5579bg2 = c5579bg.A01;
                    C5579bg parentViewpointData = C5579bg.A08;
                    if (c5579bg2 == parentViewpointData) {
                        return;
                    }
                    A06 = this.A03.A06(c5579bg2);
                    C5565bS parentViewProperties = this.A06.get(c5579bg2.A04);
                    if (A06) {
                        if (parentViewProperties == null) {
                            parentViewProperties = C5565bS.A03(this.A00);
                            rect3 = parentViewProperties.A02;
                            rect3.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
                            this.A06.put(c5579bg2.A04, parentViewProperties);
                        } else {
                            list2 = parentViewProperties.A03;
                            list2.clear();
                            if (!this.A07 || c5579bg2.A04()) {
                                parentViewProperties.A01 = EnumC5569bW.A04;
                            }
                        }
                    }
                    list = parentViewProperties.A03;
                    list.add(new Rect(rect));
                }

                @Override // com.facebook.ads.redexgen.p284X.InterfaceC4254Fw
                public final void A3x(long j2, List<Rect> viewportRects) {
                    Collection A01;
                    Collection A012;
                    List list;
                    this.A00 = j2;
                    this.A05.clear();
                    Iterator<Rect> it = viewportRects.iterator();
                    while (it.hasNext()) {
                        this.A05.add(new Rect(it.next()));
                    }
                    A01 = this.A04.A01();
                    Iterator it2 = A01.iterator();
                    while (it2.hasNext()) {
                        this.A06.remove(((C5579bg) it2.next()).A04);
                    }
                    A012 = this.A03.A01();
                    Iterator it3 = A012.iterator();
                    while (it3.hasNext()) {
                        this.A06.remove(((C5579bg) it3.next()).A04);
                    }
                    Iterator<C5565bS> it4 = this.A06.values().iterator();
                    while (it4.hasNext()) {
                        list = it4.next().A03;
                        list.clear();
                    }
                    this.A04.A04();
                    this.A03.A04();
                }

                @Override // com.facebook.ads.redexgen.p284X.InterfaceC4254Fw
                public final void A5U() {
                    Collection A00;
                    Collection A002;
                    A05(this.A04);
                    A04(this.A04);
                    A05(this.A03);
                    A04(this.A03);
                    if (this.A01 != null) {
                        String obj = toString();
                        List<Rect> list = this.A05;
                        A00 = this.A04.A00();
                        A002 = this.A03.A00();
                        new C5564bR(obj, this, list, A00, A002);
                        throw new NullPointerException(A02(Opcodes.D2L, 7, 67));
                    }
                }

                @Override // com.facebook.ads.redexgen.p284X.InterfaceC5568bV
                public final void A71(C5579bg c5579bg, Rect rect) {
                    List list;
                    rect.setEmpty();
                    list = this.A06.get(c5579bg.A04).A03;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        rect.union((Rect) it.next());
                    }
                }

                @Override // com.facebook.ads.redexgen.p284X.InterfaceC5568bV
                public final EnumC5569bW A8A(C5579bg c5579bg) {
                    EnumC5569bW enumC5569bW;
                    enumC5569bW = this.A06.get(c5579bg.A04).A01;
                    return enumC5569bW;
                }

                @Override // com.facebook.ads.redexgen.p284X.InterfaceC5568bV
                public final void A8C(Rect rect) {
                    rect.setEmpty();
                    Iterator<Rect> it = this.A05.iterator();
                    while (it.hasNext()) {
                        rect.union(it.next());
                    }
                }

                @Override // com.facebook.ads.redexgen.p284X.InterfaceC5568bV
                public final float A8D(C5579bg c5579bg) {
                    List<Rect> list;
                    C5565bS c5565bS = this.A06.get(c5579bg.A04);
                    if (c5565bS != null) {
                        Rect A00 = A00(c5565bS);
                        int height = A00.height() * A00.width();
                        int totalVisibleArea = 0;
                        list = c5565bS.A03;
                        for (Rect rect : list) {
                            totalVisibleArea += rect.height() * rect.width();
                        }
                        return totalVisibleArea / height;
                    }
                    return 0.0f;
                }

                @Override // com.facebook.ads.redexgen.p284X.InterfaceC4254Fw
                public final void AFW(InterfaceC5576bd interfaceC5576bd) {
                    this.A01 = interfaceC5576bd;
                }
            });
        }
    }
}
