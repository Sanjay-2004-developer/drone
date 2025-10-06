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

/* loaded from: classes.dex */
class g1 {

    /* renamed from: a, reason: collision with root package name */
    private static int f406a;

    /* renamed from: b, reason: collision with root package name */
    private static int f407b;

    /* renamed from: c, reason: collision with root package name */
    private static int f408c;

    /* renamed from: d, reason: collision with root package name */
    private static int f409d;

    private static class a {
        static int a(WindowManager windowManager) {
            Point point = new Point();
            windowManager.getDefaultDisplay().getSize(point);
            return point.y;
        }
    }

    private static class b {
        static int a(WindowManager windowManager) {
            Point point = new Point();
            windowManager.getDefaultDisplay().getSize(point);
            return point.x;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0141 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static float a(android.view.View r9, android.content.Context r10, boolean r11, boolean r12, boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adcolony.sdk.g1.a(android.view.View, android.content.Context, boolean, boolean, boolean, boolean):float");
    }

    private static float b(View view) {
        if (view == null) {
            return 0.0f;
        }
        if (a() < 11) {
            return 1.0f;
        }
        return view.getAlpha();
    }

    private static boolean c(View view) {
        if (view == null) {
            return false;
        }
        return view.getBackground() == null || (a() > 18 && view.getBackground().getAlpha() == 0);
    }

    private static int b(Context context) {
        int width;
        int i2;
        int i3;
        int i4 = context != null ? context.getResources().getConfiguration().orientation : -1;
        if (i4 == 2 && (i3 = f407b) > 0) {
            return i3;
        }
        if (i4 == 1 && (i2 = f409d) > 0) {
            return i2;
        }
        try {
            WindowManager windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
            if (a() >= 13) {
                width = b.a(windowManager);
            } else {
                width = windowManager.getDefaultDisplay().getWidth();
            }
            if (i4 == 2) {
                f407b = width;
            } else if (i4 == 1) {
                f409d = width;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static float a(android.view.View r11, android.graphics.Rect r12, float r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adcolony.sdk.g1.a(android.view.View, android.graphics.Rect, float, boolean):float");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0068, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.Rect a(android.graphics.Rect r2, android.graphics.Rect r3, int r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.adcolony.sdk.g1.a(android.graphics.Rect, android.graphics.Rect, int):android.graphics.Rect");
    }

    private static ArrayList<View> a(View view) {
        if ((view instanceof ViewGroup) && view.getVisibility() == 0 && b(view) != 0.0f) {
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
                    if (childAt.getVisibility() == 0 && b(childAt) != 0.0f) {
                        if (childAt instanceof ViewGroup) {
                            if (c(childAt)) {
                                listIterator.add((ViewGroup) childAt);
                                listIterator.previous();
                            } else {
                                arrayList.add(childAt);
                            }
                        } else if (!c(childAt)) {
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

    private static int a(Context context) {
        int height;
        int i2;
        int i3;
        int i4 = context != null ? context.getResources().getConfiguration().orientation : -1;
        if (i4 == 2 && (i3 = f406a) > 0) {
            return i3;
        }
        if (i4 == 1 && (i2 = f408c) > 0) {
            return i2;
        }
        try {
            WindowManager windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
            if (a() >= 13) {
                height = a.a(windowManager);
            } else {
                height = windowManager.getDefaultDisplay().getHeight();
            }
            if (i4 == 2) {
                f406a = height;
            } else if (i4 == 1) {
                f408c = height;
            }
            return height;
        } catch (Exception unused) {
            return 0;
        }
    }

    private static int a() {
        return Build.VERSION.SDK_INT;
    }
}
