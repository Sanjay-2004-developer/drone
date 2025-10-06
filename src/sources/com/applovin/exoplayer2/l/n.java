package com.applovin.exoplayer2.l;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLU;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes.dex */
public final class n {
    public static boolean acc = false;

    public static final class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    public static boolean j(Context context) {
        String eglQueryString;
        if (ai.acV < 24) {
            return false;
        }
        if (ai.acV >= 26 || !("samsung".equals(ai.acX) || "XT1650".equals(ai.acY))) {
            return (ai.acV >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains("EGL_EXT_protected_content");
        }
        return false;
    }

    public static boolean oW() {
        String eglQueryString;
        return ai.acV >= 17 && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains("EGL_KHR_surfaceless_context");
    }

    public static void oX() {
        int i2 = 0;
        while (true) {
            int glGetError = GLES20.glGetError();
            if (glGetError == 0) {
                break;
            }
            q.i("GlUtil", "glError " + GLU.gluErrorString(glGetError));
            i2 = glGetError;
        }
        if (i2 != 0) {
            aV("glError " + GLU.gluErrorString(i2));
        }
    }

    public static int e(String str, String str2) {
        int glCreateProgram = GLES20.glCreateProgram();
        oX();
        a(35633, str, glCreateProgram);
        a(35632, str2, glCreateProgram);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 1) {
            aV("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(glCreateProgram));
        }
        oX();
        return glCreateProgram;
    }

    public static FloatBuffer a(float[] fArr) {
        return (FloatBuffer) fp(fArr.length).put(fArr).flip();
    }

    public static FloatBuffer fp(int i2) {
        return ByteBuffer.allocateDirect(i2 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    private static void a(int i2, String str, int i3) {
        int glCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            aV(GLES20.glGetShaderInfoLog(glCreateShader) + ", source: " + str);
        }
        GLES20.glAttachShader(i3, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        oX();
    }

    private static void aV(String str) {
        q.i("GlUtil", str);
        if (acc) {
            throw new a(str);
        }
    }
}
