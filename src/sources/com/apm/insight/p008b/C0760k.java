package com.apm.insight.p008b;

import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import com.apm.insight.C0761c;
import java.lang.reflect.Field;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.apm.insight.b.k */
/* loaded from: classes.dex */
public class C0760k {

    /* renamed from: a */
    private static MessageQueue f1096a;

    /* renamed from: b */
    private static Field f1097b;

    /* renamed from: c */
    private static Field f1098c;

    /* renamed from: a */
    protected static Message m1254a(Message message) {
        Field field = f1098c;
        if (field != null) {
            try {
                return (Message) field.get(message);
            } catch (Exception unused) {
                return null;
            }
        }
        try {
            Field declaredField = Class.forName("android.os.Message").getDeclaredField("next");
            f1098c = declaredField;
            declaredField.setAccessible(true);
            return (Message) f1098c.get(message);
        } catch (Exception unused2) {
            return null;
        }
    }

    /* renamed from: a */
    public static Message m1255a(MessageQueue messageQueue) {
        Field field = f1097b;
        if (field != null) {
            try {
                return (Message) field.get(messageQueue);
            } catch (Exception unused) {
                return null;
            }
        }
        try {
            Field declaredField = Class.forName("android.os.MessageQueue").getDeclaredField("mMessages");
            f1097b = declaredField;
            declaredField.setAccessible(true);
            return (Message) f1097b.get(messageQueue);
        } catch (Exception unused2) {
            return null;
        }
    }

    /* renamed from: a */
    public static MessageQueue m1256a() {
        MessageQueue queue;
        if (f1096a == null && Looper.getMainLooper() != null) {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper == Looper.myLooper()) {
                queue = Looper.myQueue();
            } else if (Build.VERSION.SDK_INT >= 23) {
                queue = mainLooper.getQueue();
            } else {
                try {
                    Field declaredField = mainLooper.getClass().getDeclaredField("mQueue");
                    declaredField.setAccessible(true);
                    f1096a = (MessageQueue) declaredField.get(mainLooper);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            f1096a = queue;
        }
        return f1096a;
    }

    /* renamed from: a */
    public static JSONArray m1257a(int i2, long j2) {
        MessageQueue m1256a = m1256a();
        JSONArray jSONArray = new JSONArray();
        if (m1256a == null) {
            return jSONArray;
        }
        try {
            synchronized (m1256a) {
                Message m1255a = m1255a(m1256a);
                if (m1255a == null) {
                    return jSONArray;
                }
                int i3 = 0;
                int i4 = 0;
                while (m1255a != null && i3 < i2) {
                    i3++;
                    i4++;
                    JSONObject m1258a = m1258a(m1255a, j2);
                    try {
                        m1258a.put("id", i4);
                    } catch (JSONException unused) {
                    }
                    jSONArray.put(m1258a);
                    m1255a = m1254a(m1255a);
                }
                return jSONArray;
            }
        } catch (Throwable th) {
            C0761c.m1259a().m1267a("NPTH_CATCH", th);
            return jSONArray;
        }
    }

    /* renamed from: a */
    private static JSONObject m1258a(Message message, long j2) {
        JSONObject jSONObject = new JSONObject();
        if (message == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("when", message.getWhen() - j2);
            if (message.getCallback() != null) {
                jSONObject.put("callback", String.valueOf(message.getCallback()));
            }
            jSONObject.put("what", message.what);
            if (message.getTarget() != null) {
                jSONObject.put("target", String.valueOf(message.getTarget()));
            } else {
                jSONObject.put("barrier", message.arg1);
            }
            jSONObject.put("arg1", message.arg1);
            jSONObject.put("arg2", message.arg2);
            if (message.obj != null) {
                jSONObject.put("obj", message.obj);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }
}
