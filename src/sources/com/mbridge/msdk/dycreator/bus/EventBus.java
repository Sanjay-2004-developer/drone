package com.mbridge.msdk.dycreator.bus;

import android.os.Looper;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes3.dex */
public final class EventBus {

    /* renamed from: b */
    private static volatile EventBus f19733b;

    /* renamed from: n */
    private boolean f19745n;

    /* renamed from: a */
    static ExecutorService f19732a = Executors.newCachedThreadPool();
    public static String TAG = "Event";

    /* renamed from: c */
    private static final Map<Class<?>, List<Class<?>>> f19734c = new HashMap();

    /* renamed from: d */
    private final Map<Class<?>, CopyOnWriteArrayList<Subscription>> f19735d = new HashMap();

    /* renamed from: e */
    private final Map<Object, List<Class<?>>> f19736e = new HashMap();

    /* renamed from: f */
    private final Map<Class<?>, Object> f19737f = new ConcurrentHashMap();

    /* renamed from: g */
    private final ThreadLocal<List<Object>> f19738g = new ThreadLocal<List<Object>>() { // from class: com.mbridge.msdk.dycreator.bus.EventBus.1
        @Override // java.lang.ThreadLocal
        protected /* synthetic */ List<Object> initialValue() {
            return new ArrayList();
        }
    };

    /* renamed from: h */
    private final ThreadLocal<BooleanWrapper> f19739h = new ThreadLocal<BooleanWrapper>() { // from class: com.mbridge.msdk.dycreator.bus.EventBus.2
        @Override // java.lang.ThreadLocal
        protected /* synthetic */ BooleanWrapper initialValue() {
            return new BooleanWrapper();
        }
    };

    /* renamed from: i */
    private String f19740i = "onEvent";

    /* renamed from: j */
    private final HandlerPoster f19741j = new HandlerPoster(this, Looper.getMainLooper(), 10);

    /* renamed from: k */
    private final BackgroundPoster f19742k = new BackgroundPoster(this);

    /* renamed from: l */
    private final AsyncPoster f19743l = new AsyncPoster(this);

    /* renamed from: m */
    private final SubscriberMethodFinder f19744m = new SubscriberMethodFinder();

    /* renamed from: o */
    private boolean f19746o = true;

    /* renamed from: p */
    private Map<String, Object> f19747p = new ConcurrentHashMap();

    interface PostCallback {
        void onPostCompleted(List<SubscriberExceptionEvent> list);
    }

    public static EventBus getDefault() {
        if (f19733b == null) {
            synchronized (EventBus.class) {
                if (f19733b == null) {
                    f19733b = new EventBus();
                }
            }
        }
        return f19733b;
    }

    public static void clearCaches() {
        SubscriberMethodFinder.m24748a();
        f19734c.clear();
    }

    public static void skipMethodNameVerificationFor(Class<?> cls) {
        SubscriberMethodFinder.m24749a(cls);
    }

    public static void clearSkipMethodNameVerifications() {
        SubscriberMethodFinder.clearSkipMethodNameVerifications();
    }

    public final void configureLogSubscriberExceptions(boolean z) {
        if (this.f19745n) {
            throw new EventBusException("This method must be called before any registration");
        }
        this.f19746o = z;
    }

    public final void register(Object obj) {
        m24737a(obj, this.f19740i, false);
    }

    public final void register(String str, Object obj) {
        Map<String, Object> map = this.f19747p;
        if (map != null && map.containsKey(str)) {
            unregister(this.f19747p.get(str));
        }
        this.f19747p.put(str, obj);
        m24737a(obj, this.f19740i, false);
    }

    public final void register(Object obj, String str) {
        m24737a(obj, str, false);
    }

    public final void registerSticky(Object obj) {
        m24737a(obj, this.f19740i, true);
    }

    public final void registerSticky(Object obj, String str) {
        m24737a(obj, str, true);
    }

    /* renamed from: a */
    private void m24737a(Object obj, String str, boolean z) {
        Iterator<SubscriberMethod> it = this.f19744m.m24750a(obj.getClass(), str).iterator();
        while (it.hasNext()) {
            m24735a(obj, it.next(), z);
        }
    }

    public final void register(Object obj, Class<?> cls, Class<?>... clsArr) {
        m24738a(obj, this.f19740i, false, cls, clsArr);
    }

    public final synchronized void register(Object obj, String str, Class<?> cls, Class<?>... clsArr) {
        m24738a(obj, str, false, cls, clsArr);
    }

    public final void registerSticky(Object obj, Class<?> cls, Class<?>... clsArr) {
        m24738a(obj, this.f19740i, true, cls, clsArr);
    }

    public final synchronized void registerSticky(Object obj, String str, Class<?> cls, Class<?>... clsArr) {
        m24738a(obj, str, true, cls, clsArr);
    }

    /* renamed from: a */
    private synchronized void m24738a(Object obj, String str, boolean z, Class<?> cls, Class<?>... clsArr) {
        for (SubscriberMethod subscriberMethod : this.f19744m.m24750a(obj.getClass(), str)) {
            if (cls == subscriberMethod.f19764c) {
                m24735a(obj, subscriberMethod, z);
            } else if (clsArr != null) {
                int length = clsArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (clsArr[i2] == subscriberMethod.f19764c) {
                        m24735a(obj, subscriberMethod, z);
                        break;
                    }
                    i2++;
                }
            }
        }
    }

    /* renamed from: a */
    private void m24735a(Object obj, SubscriberMethod subscriberMethod, boolean z) {
        Object obj2;
        this.f19745n = true;
        Class<?> cls = subscriberMethod.f19764c;
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList = this.f19735d.get(cls);
        Subscription subscription = new Subscription(obj, subscriberMethod);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f19735d.put(cls, copyOnWriteArrayList);
        } else {
            Iterator<Subscription> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (it.next().equals(subscription)) {
                    throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
                }
            }
        }
        subscriberMethod.f19762a.setAccessible(true);
        copyOnWriteArrayList.add(subscription);
        List<Class<?>> list = this.f19736e.get(obj);
        if (list == null) {
            list = new ArrayList<>();
            this.f19736e.put(obj, list);
        }
        list.add(cls);
        if (z) {
            synchronized (this.f19737f) {
                obj2 = this.f19737f.get(cls);
            }
            if (obj2 != null) {
                m24734a(subscription, obj2, Looper.getMainLooper() == Looper.myLooper());
            }
        }
    }

    public final synchronized void unregister(Object obj, Class<?>... clsArr) {
        if (clsArr.length == 0) {
            throw new IllegalArgumentException("Provide at least one event class");
        }
        List<Class<?>> list = this.f19736e.get(obj);
        if (list != null) {
            for (Class<?> cls : clsArr) {
                m24736a(obj, cls);
                list.remove(cls);
            }
            if (list.isEmpty()) {
                this.f19736e.remove(obj);
            }
        } else {
            Log.w(TAG, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    /* renamed from: a */
    private void m24736a(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList = this.f19735d.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                if (copyOnWriteArrayList.get(i2).f19768a == obj) {
                    copyOnWriteArrayList.remove(i2);
                    i2--;
                    size--;
                }
                i2++;
            }
        }
    }

    public final synchronized void unregister(Object obj) {
        List<Class<?>> list = this.f19736e.get(obj);
        if (list != null) {
            Iterator<Class<?>> it = list.iterator();
            while (it.hasNext()) {
                m24736a(obj, it.next());
            }
            this.f19736e.remove(obj);
        } else {
            Log.w(TAG, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    public final synchronized void unregister(String str) {
        Map<String, Object> map = this.f19747p;
        if (map != null && map.containsKey(str)) {
            Object remove = this.f19747p.remove(str);
            List<Class<?>> list = this.f19736e.get(remove);
            if (list != null) {
                Iterator<Class<?>> it = list.iterator();
                while (it.hasNext()) {
                    m24736a(remove, it.next());
                }
                this.f19736e.remove(remove);
            } else {
                Log.w(TAG, "Subscriber to unregister was not registered before: " + remove.getClass());
            }
        }
    }

    public final void post(Object obj) {
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList;
        List<Object> list = this.f19738g.get();
        list.add(obj);
        BooleanWrapper booleanWrapper = this.f19739h.get();
        if (booleanWrapper.f19751a) {
            return;
        }
        boolean z = Looper.getMainLooper() == Looper.myLooper();
        booleanWrapper.f19751a = true;
        while (!list.isEmpty()) {
            try {
                Object remove = list.remove(0);
                if (remove != null) {
                    try {
                        Class<?> cls = remove.getClass();
                        List<Class<?>> m24732a = m24732a(cls);
                        int size = m24732a.size();
                        boolean z2 = false;
                        for (int i2 = 0; i2 < size; i2++) {
                            Class<?> cls2 = m24732a.get(i2);
                            synchronized (this) {
                                copyOnWriteArrayList = this.f19735d.get(cls2);
                            }
                            if (copyOnWriteArrayList != null) {
                                Iterator<Subscription> it = copyOnWriteArrayList.iterator();
                                while (it.hasNext()) {
                                    m24734a(it.next(), remove, z);
                                }
                                z2 = true;
                            }
                        }
                        if (!z2) {
                            Log.d(TAG, "No subscripers registered for event " + cls);
                            if (cls != NoSubscriberEvent.class && cls != SubscriberExceptionEvent.class) {
                                post(new NoSubscriberEvent(this, remove));
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            } finally {
                booleanWrapper.f19751a = false;
            }
        }
    }

    public final void postSticky(Object obj) {
        post(obj);
        synchronized (this.f19737f) {
            this.f19737f.put(obj.getClass(), obj);
        }
    }

    public final Object getStickyEvent(Class<?> cls) {
        Object obj;
        synchronized (this.f19737f) {
            obj = this.f19737f.get(cls);
        }
        return obj;
    }

    public final Object removeStickyEvent(Class<?> cls) {
        Object remove;
        synchronized (this.f19737f) {
            remove = this.f19737f.remove(cls);
        }
        return remove;
    }

    public final boolean removeStickyEvent(Object obj) {
        synchronized (this.f19737f) {
            Class<?> cls = obj.getClass();
            if (!obj.equals(this.f19737f.get(cls))) {
                return false;
            }
            this.f19737f.remove(cls);
            return true;
        }
    }

    public final void release() {
        if (f19733b != null) {
            f19733b = null;
            f19732a = null;
            Map<Class<?>, List<Class<?>>> map = f19734c;
            if (map != null && map.size() > 0) {
                map.clear();
            }
            Map<Class<?>, CopyOnWriteArrayList<Subscription>> map2 = this.f19735d;
            if (map2 != null && map2.size() > 0) {
                this.f19735d.clear();
            }
            Map<Object, List<Class<?>>> map3 = this.f19736e;
            if (map3 != null && map3.size() > 0) {
                this.f19736e.clear();
            }
            Map<Class<?>, Object> map4 = this.f19737f;
            if (map4 != null && map4.size() > 0) {
                this.f19737f.clear();
            }
            Map<String, Object> map5 = this.f19747p;
            if (map5 == null || map5.size() <= 0) {
                return;
            }
            this.f19747p.clear();
        }
    }

    /* renamed from: com.mbridge.msdk.dycreator.bus.EventBus$3 */
    static /* synthetic */ class C74393 {

        /* renamed from: a */
        static final /* synthetic */ int[] f19750a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f19750a = iArr;
            try {
                iArr[ThreadMode.PostThread.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19750a[ThreadMode.MainThread.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19750a[ThreadMode.BackgroundThread.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19750a[ThreadMode.Async.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    private void m24734a(Subscription subscription, Object obj, boolean z) {
        int i2 = C74393.f19750a[subscription.f19769b.f19763b.ordinal()];
        if (i2 == 1) {
            m24733a(subscription, obj);
            return;
        }
        if (i2 == 2) {
            if (z) {
                m24733a(subscription, obj);
                return;
            } else {
                this.f19741j.m24741a(subscription, obj);
                return;
            }
        }
        if (i2 == 3) {
            if (z) {
                this.f19742k.enqueue(subscription, obj);
                return;
            } else {
                m24733a(subscription, obj);
                return;
            }
        }
        if (i2 == 4) {
            this.f19743l.enqueue(subscription, obj);
        } else {
            throw new IllegalStateException("Unknown thread mode: " + subscription.f19769b.f19763b);
        }
    }

    /* renamed from: a */
    private List<Class<?>> m24732a(Class<?> cls) {
        List<Class<?>> list;
        Map<Class<?>, List<Class<?>>> map = f19734c;
        synchronized (map) {
            list = map.get(cls);
            if (list == null) {
                list = new ArrayList<>();
                for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
                    list.add(cls2);
                    m24739a(list, cls2.getInterfaces());
                }
                f19734c.put(cls, list);
            }
        }
        return list;
    }

    /* renamed from: a */
    private static void m24739a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                m24739a(list, cls.getInterfaces());
            }
        }
    }

    /* renamed from: a */
    final void m24740a(PendingPost pendingPost) {
        Object obj = pendingPost.f19757a;
        Subscription subscription = pendingPost.f19758b;
        PendingPost.m24743a(pendingPost);
        m24733a(subscription, obj);
    }

    /* renamed from: a */
    private void m24733a(Subscription subscription, Object obj) throws Error {
        try {
            subscription.f19769b.f19762a.invoke(subscription.f19768a, obj);
        } catch (IllegalAccessException e2) {
            throw new IllegalStateException("Unexpected exception", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (obj instanceof SubscriberExceptionEvent) {
                Log.e(TAG, "SubscriberExceptionEvent subscriber " + subscription.f19768a.getClass() + " threw an exception", cause);
                SubscriberExceptionEvent subscriberExceptionEvent = (SubscriberExceptionEvent) obj;
                Log.e(TAG, "Initial event " + subscriberExceptionEvent.causingEvent + " caused exception in " + subscriberExceptionEvent.causingSubscriber, subscriberExceptionEvent.throwable);
                return;
            }
            if (this.f19746o) {
                Log.e(TAG, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + subscription.f19768a.getClass(), cause);
            }
            post(new SubscriberExceptionEvent(this, cause, obj, subscription.f19768a));
        }
    }

    static final class BooleanWrapper {

        /* renamed from: a */
        boolean f19751a;

        BooleanWrapper() {
        }
    }
}
