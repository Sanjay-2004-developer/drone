package com.applovin.exoplayer2.p063l;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLU;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* renamed from: com.applovin.exoplayer2.l.n */
/* loaded from: classes.dex */
public final class C1406n {
    public static boolean acc = false;

    /* renamed from: com.applovin.exoplayer2.l.n$a */
    public static final class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    /* renamed from: j */
    public static boolean m5983j(Context context) {
        String eglQueryString;
        if (C1392ai.acV < 24) {
            return false;
        }
        if (C1392ai.acV >= 26 || !("samsung".equals(C1392ai.acX) || "XT1650".equals(C1392ai.acY))) {
            return (C1392ai.acV >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains("EGL_EXT_protected_content");
        }
        return false;
    }

    /* renamed from: oW */
    public static boolean m5984oW() {
        String eglQueryString;
        return C1392ai.acV >= 17 && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains("EGL_KHR_surfaceless_context");
    }

    /* renamed from: oX */
    public static void m5985oX() {
        int i2 = 0;
        while (true) {
            int glGetError = GLES20.glGetError();
            if (glGetError == 0) {
                break;
            }
            C1409q.m6002i("GlUtil", "glError " + GLU.gluErrorString(glGetError));
            i2 = glGetError;
        }
        if (i2 != 0) {
            m5980aV("glError " + GLU.gluErrorString(i2));
        }
    }

    /* renamed from: e */
    public static int m5981e(String str, String str2) {
        int glCreateProgram = GLES20.glCreateProgram();
        m5985oX();
        m5979a(35633, str, glCreateProgram);
        m5979a(35632, str2, glCreateProgram);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 1) {
            m5980aV("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(glCreateProgram));
        }
        m5985oX();
        return glCreateProgram;
    }

    /* renamed from: a */
    public static FloatBuffer m5978a(float[] fArr) {
        return (FloatBuffer) m5982fp(fArr.length).put(fArr).flip();
    }

    /* renamed from: fp */
    public static FloatBuffer m5982fp(int i2) {
        return ByteBuffer.allocateDirect(i2 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    /* renamed from: a */
    private static void m5979a(int i2, String str, int i3) {
        int glCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            m5980aV(GLES20.glGetShaderInfoLog(glCreateShader) + ", source: " + str);
        }
        GLES20.glAttachShader(i3, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        m5985oX();
    }

    /* renamed from: aV */
    private static void m5980aV(String str) {
        C1409q.m6002i("GlUtil", str);
        if (acc) {
            throw new a(str);
        }
    }
}
