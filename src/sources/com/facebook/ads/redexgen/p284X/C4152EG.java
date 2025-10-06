package com.facebook.ads.redexgen.p284X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.EG */
/* loaded from: assets/audience_network.dex */
public final class C4152EG extends AbstractC5421Yy {
    public static TimeInterpolator A0B;
    public static String[] A0C = {"K3xavpXOVVnTPS8V8FmisIpuez1NdmFn", "QjoCrUVtXYT15qNhmppxWCsnlOvXMRWn", "HVYav4KnfeU3lAWSFDiSVAYelCZD7hW1", "SKhwmHHGUoQzTLK2kw5WKB1efbL3jYLm", "aZpNXGptJoOcjVlsPlgA0RFw1bcc4fI1", "y8DDj9eTKGlZyxtiH83YwnquX80t2qUq", "Eqht3urb", "PkOCx2w9GPXTa0iGANdHxOJetOGxrMw0"};
    public ArrayList<AbstractC36094u> A0A = new ArrayList<>();
    public ArrayList<AbstractC36094u> A07 = new ArrayList<>();
    public ArrayList<C35644A> A09 = new ArrayList<>();
    public ArrayList<C356349> A08 = new ArrayList<>();
    public ArrayList<ArrayList<AbstractC36094u>> A01 = new ArrayList<>();
    public ArrayList<ArrayList<C35644A>> A05 = new ArrayList<>();
    public ArrayList<ArrayList<C356349>> A03 = new ArrayList<>();
    public ArrayList<AbstractC36094u> A00 = new ArrayList<>();
    public ArrayList<AbstractC36094u> A04 = new ArrayList<>();
    public ArrayList<AbstractC36094u> A06 = new ArrayList<>();
    public ArrayList<AbstractC36094u> A02 = new ArrayList<>();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC35874Y
    public final void A0I() {
        for (int size = this.A09.size() - 1; size >= 0; size--) {
            C35644A c35644a = this.A09.get(size);
            View view = c35644a.A04.A0H;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            A0O(c35644a.A04);
            this.A09.remove(size);
        }
        for (int size2 = this.A0A.size() - 1; size2 >= 0; size2--) {
            A0P(this.A0A.get(size2));
            this.A0A.remove(size2);
        }
        for (int size3 = this.A07.size() - 1; size3 >= 0; size3--) {
            AbstractC36094u abstractC36094u = this.A07.get(size3);
            abstractC36094u.A0H.setAlpha(1.0f);
            A0N(abstractC36094u);
            this.A07.remove(size3);
        }
        for (int size4 = this.A08.size() - 1; size4 >= 0; size4--) {
            A01(this.A08.get(size4));
        }
        this.A08.clear();
        if (A0L()) {
            for (int size5 = this.A05.size() - 1; size5 >= 0; size5--) {
                ArrayList<C35644A> arrayList = this.A05.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    C35644A c35644a2 = arrayList.get(size6);
                    View view2 = c35644a2.A04.A0H;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    A0O(c35644a2.A04);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.A05.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.A01.size() - 1; size7 >= 0; size7--) {
                ArrayList<AbstractC36094u> arrayList2 = this.A01.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    AbstractC36094u abstractC36094u2 = arrayList2.get(size8);
                    abstractC36094u2.A0H.setAlpha(1.0f);
                    A0N(abstractC36094u2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.A01.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.A03.size() - 1; size9 >= 0; size9--) {
                ArrayList<C356349> arrayList3 = this.A03.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    A01(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.A03.remove(arrayList3);
                    }
                }
            }
            A05(this.A06);
            A05(this.A04);
            A05(this.A00);
            A05(this.A02);
            A0A();
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC5421Yy
    public final boolean A0T(AbstractC36094u abstractC36094u, int i2, int i3, int i4, int i5) {
        View view = abstractC36094u.A0H;
        int translationX = i2 + ((int) abstractC36094u.A0H.getTranslationX());
        int translationY = i3 + ((int) abstractC36094u.A0H.getTranslationY());
        A04(abstractC36094u);
        int i6 = i4 - translationX;
        int i7 = i5 - translationY;
        if (i6 == 0 && i7 == 0) {
            A0O(abstractC36094u);
            return false;
        }
        if (i6 != 0) {
            view.setTranslationX(-i6);
        }
        if (i7 != 0) {
            view.setTranslationY(-i7);
        }
        this.A09.add(new C35644A(abstractC36094u, translationX, translationY, i4, i5));
        return true;
    }

    private void A01(C356349 c356349) {
        if (c356349.A05 != null) {
            A07(c356349, c356349.A05);
        }
        if (c356349.A04 != null) {
            A07(c356349, c356349.A04);
        }
    }

    private void A03(final AbstractC36094u abstractC36094u) {
        final View view = abstractC36094u.A0H;
        final ViewPropertyAnimator animate = view.animate();
        this.A06.add(abstractC36094u);
        ViewPropertyAnimator animation = animate.setDuration(A07());
        animation.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.facebook.ads.redexgen.X.44
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                view.setAlpha(1.0f);
                C4152EG.this.A0P(abstractC36094u);
                C4152EG.this.A06.remove(abstractC36094u);
                C4152EG.this.A0V();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        }).start();
    }

    private void A04(AbstractC36094u abstractC36094u) {
        if (A0B == null) {
            A0B = new ValueAnimator().getInterpolator();
        }
        abstractC36094u.A0H.animate().setInterpolator(A0B);
        A0K(abstractC36094u);
    }

    private final void A05(List<AbstractC36094u> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).A0H.animate().cancel();
        }
    }

    private void A06(List<C356349> list, AbstractC36094u abstractC36094u) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C356349 changeInfo = list.get(size);
            if (A07(changeInfo, abstractC36094u) && changeInfo.A05 == null && changeInfo.A04 == null) {
                list.remove(changeInfo);
            }
        }
    }

    private boolean A07(C356349 c356349, AbstractC36094u abstractC36094u) {
        boolean z = false;
        if (c356349.A04 == abstractC36094u) {
            c356349.A04 = null;
        } else if (c356349.A05 == abstractC36094u) {
            c356349.A05 = null;
            z = true;
        } else {
            return false;
        }
        abstractC36094u.A0H.setAlpha(1.0f);
        abstractC36094u.A0H.setTranslationX(0.0f);
        abstractC36094u.A0H.setTranslationY(0.0f);
        A0Q(abstractC36094u, z);
        return true;
    }

    /* JADX WARN: Incorrect condition in loop: B:10:0x0033 */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC35874Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A0J() {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C4152EG.A0J():void");
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35874Y
    public final void A0K(AbstractC36094u abstractC36094u) {
        View view = abstractC36094u.A0H;
        view.animate().cancel();
        for (int i2 = this.A09.size() - 1; i2 >= 0; i2--) {
            if (this.A09.get(i2).A04 == abstractC36094u) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                A0O(abstractC36094u);
                this.A09.remove(i2);
            }
        }
        A06(this.A08, abstractC36094u);
        if (this.A0A.remove(abstractC36094u)) {
            view.setAlpha(1.0f);
            A0P(abstractC36094u);
        }
        if (this.A07.remove(abstractC36094u)) {
            view.setAlpha(1.0f);
            A0N(abstractC36094u);
        }
        for (int i3 = this.A03.size() - 1; i3 >= 0; i3--) {
            ArrayList<C356349> arrayList = this.A03.get(i3);
            A06(arrayList, abstractC36094u);
            if (arrayList.isEmpty()) {
                this.A03.remove(i3);
            }
        }
        for (int j2 = this.A05.size() - 1; j2 >= 0; j2--) {
            ArrayList<C35644A> arrayList2 = this.A05.get(j2);
            int size = arrayList2.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                if (arrayList2.get(size).A04 == abstractC36094u) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    String[] strArr = A0C;
                    String str = strArr[4];
                    String str2 = strArr[3];
                    int i4 = str.charAt(9);
                    if (i4 != str2.charAt(9)) {
                        throw new RuntimeException();
                    }
                    A0C[1] = "ZnQkkSK02m4qlFQsfXGc8k1uWyp7aRL1";
                    A0O(abstractC36094u);
                    arrayList2.remove(size);
                    if (arrayList2.isEmpty()) {
                        this.A05.remove(j2);
                    }
                } else {
                    size--;
                }
            }
        }
        int size2 = this.A01.size();
        if (A0C[0].charAt(3) == 'S') {
            throw new RuntimeException();
        }
        A0C[7] = "NHib0yCpDtVNZGbvtAXjIsv6RzrfBwwf";
        for (int i5 = size2 - 1; i5 >= 0; i5--) {
            ArrayList<AbstractC36094u> arrayList3 = this.A01.get(i5);
            if (arrayList3.remove(abstractC36094u)) {
                view.setAlpha(1.0f);
                A0N(abstractC36094u);
                if (arrayList3.isEmpty()) {
                    this.A01.remove(i5);
                }
            }
        }
        this.A06.remove(abstractC36094u);
        this.A00.remove(abstractC36094u);
        this.A02.remove(abstractC36094u);
        this.A04.remove(abstractC36094u);
        A0V();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0071, code lost:
    
        if (r3 != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0079, code lost:
    
        if (r4.A02.isEmpty() == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0081, code lost:
    
        if (r4.A05.isEmpty() == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0089, code lost:
    
        if (r4.A01.isEmpty() == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008b, code lost:
    
        r3 = r4.A03;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009a, code lost:
    
        if (com.facebook.ads.redexgen.p284X.C4152EG.A0C[7].charAt(30) == 'w') goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a1, code lost:
    
        throw new java.lang.RuntimeException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ab, code lost:
    
        com.facebook.ads.redexgen.p284X.C4152EG.A0C[7] = "80rjjAfjuSoUPBYOWBOUrC4mhnJBtDwK";
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b6, code lost:
    
        if (r3.isEmpty() != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ba, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a2, code lost:
    
        if (r3 != false) goto L20;
     */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC35874Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean A0L() {
        /*
            r4 = this;
            java.util.ArrayList<com.facebook.ads.redexgen.X.4u> r0 = r4.A07
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb8
            java.util.ArrayList<com.facebook.ads.redexgen.X.49> r0 = r4.A08
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb8
            java.util.ArrayList<com.facebook.ads.redexgen.X.4A> r0 = r4.A09
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb8
            java.util.ArrayList<com.facebook.ads.redexgen.X.4u> r0 = r4.A0A
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb8
            java.util.ArrayList<com.facebook.ads.redexgen.X.4u> r0 = r4.A04
            boolean r3 = r0.isEmpty()
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C4152EG.A0C
            r0 = 2
            r1 = r2[r0]
            r0 = 5
            r2 = r2[r0]
            r0 = 18
            char r1 = r1.charAt(r0)
            char r0 = r2.charAt(r0)
            if (r1 == r0) goto La5
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C4152EG.A0C
            java.lang.String r1 = "HATKbuX1ioRbKjbJza4uRkbMkwnilInw"
            r0 = 4
            r2[r0] = r1
            java.lang.String r1 = "55W5G9gSwoJRpeM2nuMk9rdzPBhIsXI5"
            r0 = 3
            r2[r0] = r1
            if (r3 == 0) goto Lb8
            java.util.ArrayList<com.facebook.ads.redexgen.X.4u> r0 = r4.A06
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb8
            java.util.ArrayList<com.facebook.ads.redexgen.X.4u> r0 = r4.A00
            boolean r3 = r0.isEmpty()
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C4152EG.A0C
            r0 = 2
            r1 = r2[r0]
            r0 = 5
            r2 = r2[r0]
            r0 = 18
            char r1 = r1.charAt(r0)
            char r0 = r2.charAt(r0)
            if (r1 == r0) goto La2
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C4152EG.A0C
            java.lang.String r1 = "PBqWGImhwZdo7IXQpaNFK9QlBHxMp4wk"
            r0 = 7
            r2[r0] = r1
            if (r3 == 0) goto Lb8
        L73:
            java.util.ArrayList<com.facebook.ads.redexgen.X.4u> r0 = r4.A02
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb8
            java.util.ArrayList<java.util.ArrayList<com.facebook.ads.redexgen.X.4A>> r0 = r4.A05
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb8
            java.util.ArrayList<java.util.ArrayList<com.facebook.ads.redexgen.X.4u>> r0 = r4.A01
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb8
            java.util.ArrayList<java.util.ArrayList<com.facebook.ads.redexgen.X.49>> r3 = r4.A03
            java.lang.String[] r1 = com.facebook.ads.redexgen.p284X.C4152EG.A0C
            r0 = 7
            r1 = r1[r0]
            r0 = 30
            char r1 = r1.charAt(r0)
            r0 = 119(0x77, float:1.67E-43)
            if (r1 == r0) goto Lab
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        La2:
            if (r3 == 0) goto Lb8
            goto L73
        La5:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        Lab:
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C4152EG.A0C
            java.lang.String r1 = "80rjjAfjuSoUPBYOWBOUrC4mhnJBtDwK"
            r0 = 7
            r2[r0] = r1
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto Lba
        Lb8:
            r0 = 1
        Lb9:
            return r0
        Lba:
            r0 = 0
            goto Lb9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C4152EG.A0L():boolean");
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35874Y
    public final boolean A0M(AbstractC36094u abstractC36094u, List<Object> payloads) {
        return !payloads.isEmpty() || super.A0M(abstractC36094u, payloads);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5421Yy
    public final boolean A0R(AbstractC36094u abstractC36094u) {
        A04(abstractC36094u);
        abstractC36094u.A0H.setAlpha(0.0f);
        this.A07.add(abstractC36094u);
        return true;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5421Yy
    public final boolean A0S(AbstractC36094u abstractC36094u) {
        A04(abstractC36094u);
        this.A0A.add(abstractC36094u);
        return true;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5421Yy
    public final boolean A0U(AbstractC36094u abstractC36094u, AbstractC36094u abstractC36094u2, int i2, int i3, int i4, int i5) {
        if (abstractC36094u == abstractC36094u2) {
            return A0T(abstractC36094u, i2, i3, i4, i5);
        }
        float translationX = abstractC36094u.A0H.getTranslationX();
        float translationY = abstractC36094u.A0H.getTranslationY();
        float prevTranslationY = abstractC36094u.A0H.getAlpha();
        A04(abstractC36094u);
        float prevTranslationX = i4 - i2;
        int deltaY = (int) (prevTranslationX - translationX);
        float prevTranslationX2 = i5 - i3;
        int deltaX = (int) (prevTranslationX2 - translationY);
        abstractC36094u.A0H.setTranslationX(translationX);
        abstractC36094u.A0H.setTranslationY(translationY);
        abstractC36094u.A0H.setAlpha(prevTranslationY);
        if (abstractC36094u2 != null) {
            A04(abstractC36094u2);
            float prevTranslationX3 = -deltaY;
            abstractC36094u2.A0H.setTranslationX(prevTranslationX3);
            float prevTranslationX4 = -deltaX;
            abstractC36094u2.A0H.setTranslationY(prevTranslationX4);
            abstractC36094u2.A0H.setAlpha(0.0f);
        }
        this.A08.add(new C356349(abstractC36094u, abstractC36094u2, i2, i3, i4, i5));
        return true;
    }

    public final void A0V() {
        if (!A0L()) {
            A0A();
        }
    }

    public final void A0W(final C356349 c356349) {
        final View view;
        AbstractC36094u holder = c356349.A05;
        if (holder == null) {
            view = null;
        } else {
            view = holder.A0H;
        }
        AbstractC36094u holder2 = c356349.A04;
        final View view2 = holder2 != null ? holder2.A0H : null;
        if (view != null) {
            final ViewPropertyAnimator oldViewAnim = view.animate().setDuration(A05());
            this.A02.add(c356349.A05);
            oldViewAnim.translationX(c356349.A02 - c356349.A00);
            oldViewAnim.translationY(c356349.A03 - c356349.A01);
            oldViewAnim.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.facebook.ads.redexgen.X.47
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    oldViewAnim.setListener(null);
                    view.setAlpha(1.0f);
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    C4152EG.this.A0Q(c356349.A05, true);
                    C4152EG.this.A02.remove(c356349.A05);
                    C4152EG.this.A0V();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }
            }).start();
        }
        if (view2 != null) {
            final ViewPropertyAnimator animate = view2.animate();
            this.A02.add(c356349.A04);
            animate.translationX(0.0f).translationY(0.0f).setDuration(A05()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: com.facebook.ads.redexgen.X.48
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    animate.setListener(null);
                    view2.setAlpha(1.0f);
                    view2.setTranslationX(0.0f);
                    view2.setTranslationY(0.0f);
                    C4152EG.this.A0Q(c356349.A04, false);
                    C4152EG.this.A02.remove(c356349.A04);
                    C4152EG.this.A0V();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }
            }).start();
        }
    }

    public final void A0X(final AbstractC36094u abstractC36094u) {
        final View view = abstractC36094u.A0H;
        final ViewPropertyAnimator animate = view.animate();
        this.A00.add(abstractC36094u);
        ViewPropertyAnimator animation = animate.alpha(1.0f).setDuration(A04());
        animation.setListener(new AnimatorListenerAdapter() { // from class: com.facebook.ads.redexgen.X.45
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                view.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                C4152EG.this.A0N(abstractC36094u);
                C4152EG.this.A00.remove(abstractC36094u);
                C4152EG.this.A0V();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        }).start();
    }

    public final void A0Y(final AbstractC36094u abstractC36094u, int i2, int i3, int i4, int i5) {
        final View view = abstractC36094u.A0H;
        final int i6 = i4 - i2;
        final int i7 = i5 - i3;
        if (i6 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i7 != 0) {
            view.animate().translationY(0.0f);
        }
        final ViewPropertyAnimator animate = view.animate();
        this.A04.add(abstractC36094u);
        animate.setDuration(A06()).setListener(new AnimatorListenerAdapter() { // from class: com.facebook.ads.redexgen.X.46
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                if (i6 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i7 != 0) {
                    view.setTranslationY(0.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                animate.setListener(null);
                C4152EG.this.A0O(abstractC36094u);
                C4152EG.this.A04.remove(abstractC36094u);
                C4152EG.this.A0V();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        }).start();
    }
}
