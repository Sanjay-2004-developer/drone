package com.adcolony.sdk;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.ListIterator;

/* renamed from: com.adcolony.sdk.g1 */
/* loaded from: classes.dex */
class C0673g1 {

    /* renamed from: a */
    private static int f504a;

    /* renamed from: b */
    private static int f505b;

    /* renamed from: c */
    private static int f506c;

    /* renamed from: d */
    private static int f507d;

    /* renamed from: com.adcolony.sdk.g1$a */
    private static class a {
        /* renamed from: a */
        static int m535a(WindowManager windowManager) {
            Point point = new Point();
            windowManager.getDefaultDisplay().getSize(point);
            return point.y;
        }
    }

    /* renamed from: com.adcolony.sdk.g1$b */
    private static class b {
        /* renamed from: a */
        static int m536a(WindowManager windowManager) {
            Point point = new Point();
            windowManager.getDefaultDisplay().getSize(point);
            return point.x;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0141 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0142  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static float m526a(android.view.View r9, android.content.Context r10, boolean r11, boolean r12, boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adcolony.sdk.C0673g1.m526a(android.view.View, android.content.Context, boolean, boolean, boolean, boolean):float");
    }

    /* renamed from: b */
    private static float m532b(View view) {
        if (view == null) {
            return 0.0f;
        }
        if (m528a() < 11) {
            return 1.0f;
        }
        return view.getAlpha();
    }

    /* renamed from: c */
    private static boolean m534c(View view) {
        if (view == null) {
            return false;
        }
        return view.getBackground() == null || (m528a() > 18 && view.getBackground().getAlpha() == 0);
    }

    /* renamed from: b */
    private static int m533b(Context context) {
        int width;
        int i2;
        int i3;
        int i4 = context != null ? context.getResources().getConfiguration().orientation : -1;
        if (i4 == 2 && (i3 = f505b) > 0) {
            return i3;
        }
        if (i4 == 1 && (i2 = f507d) > 0) {
            return i2;
        }
        try {
            WindowManager windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
            if (m528a() >= 13) {
                width = b.m536a(windowManager);
            } else {
                width = windowManager.getDefaultDisplay().getWidth();
            }
            if (i4 == 2) {
                f505b = width;
            } else if (i4 == 1) {
                f507d = width;
            }
            return width;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
    
        return r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006e, code lost:
    
        return r13;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static float m527a(android.view.View r11, android.graphics.Rect r12, float r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adcolony.sdk.C0673g1.m527a(android.view.View, android.graphics.Rect, float, boolean):float");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0068, code lost:
    
        return r0;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.Rect m530a(android.graphics.Rect r2, android.graphics.Rect r3, int r4) {
        /*
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            switch(r4) {
                case 1: goto L5d;
                case 2: goto L51;
                case 3: goto L45;
                case 4: goto L39;
                case 5: goto L2d;
                case 6: goto L21;
                case 7: goto L15;
                case 8: goto L9;
                default: goto L8;
            }
        L8:
            goto L68
        L9:
            int r2 = r2.left
            int r4 = r3.top
            int r1 = r3.left
            int r3 = r3.bottom
            r0.set(r2, r4, r1, r3)
            goto L68
        L15:
            int r4 = r2.left
            int r1 = r3.bottom
            int r3 = r3.left
            int r2 = r2.bottom
            r0.set(r4, r1, r3, r2)
            goto L68
        L21:
            int r4 = r3.left
            int r1 = r3.bottom
            int r3 = r3.right
            int r2 = r2.bottom
            r0.set(r4, r1, r3, r2)
            goto L68
        L2d:
            int r4 = r3.right
            int r3 = r3.bottom
            int r1 = r2.right
            int r2 = r2.bottom
            r0.set(r4, r3, r1, r2)
            goto L68
        L39:
            int r4 = r3.right
            int r1 = r3.top
            int r2 = r2.right
            int r3 = r3.bottom
            r0.set(r4, r1, r2, r3)
            goto L68
        L45:
            int r4 = r3.right
            int r1 = r2.top
            int r2 = r2.right
            int r3 = r3.top
            r0.set(r4, r1, r2, r3)
            goto L68
        L51:
            int r4 = r3.left
            int r2 = r2.top
            int r1 = r3.right
            int r3 = r3.top
            r0.set(r4, r2, r1, r3)
            goto L68
        L5d:
            int r4 = r2.left
            int r2 = r2.top
            int r1 = r3.left
            int r3 = r3.top
            r0.set(r4, r2, r1, r3)
        L68:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adcolony.sdk.C0673g1.m530a(android.graphics.Rect, android.graphics.Rect, int):android.graphics.Rect");
    }

    /* renamed from: a */
    private static ArrayList<View> m531a(View view) {
        if ((view instanceof ViewGroup) && view.getVisibility() == 0 && m532b(view) != 0.0f) {
            LinkedList linkedList = new LinkedList();
            ArrayList<View> arrayList = new ArrayList<>();
            linkedList.add((ViewGroup) view);
            ListIterator listIterator = linkedList.listIterator();
            while (listIterator.hasNext()) {
                ViewGroup viewGroup = (ViewGroup) listIterator.next();
                listIterator.remove();
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    if (childAt.getVisibility() == 0 && m532b(childAt) != 0.0f) {
                        if (childAt instanceof ViewGroup) {
                            if (m534c(childAt)) {
                                listIterator.add((ViewGroup) childAt);
                                listIterator.previous();
                            } else {
                                arrayList.add(childAt);
                            }
                        } else if (!m534c(childAt)) {
                            arrayList.add(childAt);
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static int m529a(Context context) {
        int height;
        int i2;
        int i3;
        int i4 = context != null ? context.getResources().getConfiguration().orientation : -1;
        if (i4 == 2 && (i3 = f504a) > 0) {
            return i3;
        }
        if (i4 == 1 && (i2 = f506c) > 0) {
            return i2;
        }
        try {
            WindowManager windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
            if (m528a() >= 13) {
                height = a.m535a(windowManager);
            } else {
                height = windowManager.getDefaultDisplay().getHeight();
            }
            if (i4 == 2) {
                f504a = height;
            } else if (i4 == 1) {
                f506c = height;
            }
            return height;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: a */
    private static int m528a() {
        return Build.VERSION.SDK_INT;
    }
}
