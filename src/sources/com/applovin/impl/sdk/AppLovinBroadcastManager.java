package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class AppLovinBroadcastManager {
    private static final Map<Receiver, ArrayList<C1674b>> azG = new HashMap();
    private static final Map<String, ArrayList<C1674b>> azH = new HashMap();
    private static final ArrayList<C1673a> azI = new ArrayList<>();
    private static final Handler acG = new Handler(Looper.getMainLooper()) { // from class: com.applovin.impl.sdk.AppLovinBroadcastManager.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                AppLovinBroadcastManager.m8401AT();
            } else {
                super.handleMessage(message);
            }
        }
    };

    public interface Receiver {
        void onReceive(Intent intent, Map<String, Object> map);
    }

    /* renamed from: com.applovin.impl.sdk.AppLovinBroadcastManager$b */
    private static class C1674b {
        final IntentFilter azM;
        final Receiver azN;
        boolean azO;
        boolean azP;

        C1674b(IntentFilter intentFilter, Receiver receiver) {
            this.azM = intentFilter;
            this.azN = receiver;
        }
    }

    /* renamed from: com.applovin.impl.sdk.AppLovinBroadcastManager$a */
    private static class C1673a {
        final Intent azJ;
        final Map<String, Object> azK;
        final List<C1674b> azL;

        C1673a(Intent intent, Map<String, Object> map, List<C1674b> list) {
            this.azJ = intent;
            this.azK = map;
            this.azL = list;
        }
    }

    public static void registerReceiver(Receiver receiver, IntentFilter intentFilter) {
        Map<Receiver, ArrayList<C1674b>> map = azG;
        synchronized (map) {
            C1674b c1674b = new C1674b(intentFilter, receiver);
            ArrayList<C1674b> arrayList = map.get(receiver);
            if (arrayList == null) {
                arrayList = new ArrayList<>(1);
                map.put(receiver, arrayList);
            }
            arrayList.add(c1674b);
            Iterator<String> actionsIterator = intentFilter.actionsIterator();
            while (actionsIterator.hasNext()) {
                String next = actionsIterator.next();
                Map<String, ArrayList<C1674b>> map2 = azH;
                ArrayList<C1674b> arrayList2 = map2.get(next);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>(1);
                    map2.put(next, arrayList2);
                }
                arrayList2.add(c1674b);
            }
        }
    }

    public static void unregisterReceiver(Receiver receiver) {
        Map<Receiver, ArrayList<C1674b>> map = azG;
        synchronized (map) {
            ArrayList<C1674b> remove = map.remove(receiver);
            if (remove == null) {
                return;
            }
            for (C1674b c1674b : remove) {
                c1674b.azP = true;
                Iterator<String> actionsIterator = c1674b.azM.actionsIterator();
                while (actionsIterator.hasNext()) {
                    String next = actionsIterator.next();
                    ArrayList<C1674b> arrayList = azH.get(next);
                    if (arrayList != null) {
                        Iterator<C1674b> it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (it.next().azN == receiver) {
                                c1674b.azP = true;
                                it.remove();
                            }
                        }
                        if (arrayList.size() <= 0) {
                            azH.remove(next);
                        }
                    }
                }
            }
        }
    }

    public static boolean sendBroadcast(Intent intent, Map<String, Object> map) {
        synchronized (azG) {
            List<C1674b> m8403a = m8403a(intent);
            if (m8403a == null) {
                return false;
            }
            azI.add(new C1673a(intent, map, m8403a));
            Handler handler = acG;
            if (!handler.hasMessages(1)) {
                handler.sendEmptyMessage(1);
            }
            return true;
        }
    }

    public static boolean sendBroadcastWithAdObject(String str, Object obj) {
        HashMap hashMap = new HashMap(1);
        hashMap.put("ad", obj);
        return sendBroadcast(new Intent(str), hashMap);
    }

    public static void sendBroadcastSync(Intent intent, Map<String, Object> map) {
        List<C1674b> m8403a = m8403a(intent);
        if (m8403a == null) {
            return;
        }
        for (C1674b c1674b : m8403a) {
            if (!c1674b.azP) {
                c1674b.azN.onReceive(intent, map);
            }
        }
    }

    public static void sendBroadcastSyncWithPendingBroadcasts(Intent intent, Map<String, Object> map) {
        if (sendBroadcast(intent, map)) {
            m8401AT();
        }
    }

    /* renamed from: a */
    private static List<C1674b> m8403a(Intent intent) {
        synchronized (azG) {
            String action = intent.getAction();
            Uri data = intent.getData();
            String scheme = intent.getScheme();
            Set<String> categories = intent.getCategories();
            ArrayList<C1674b> arrayList = azH.get(action);
            if (arrayList == null) {
                return null;
            }
            ArrayList arrayList2 = null;
            for (C1674b c1674b : arrayList) {
                if (!c1674b.azO && c1674b.azM.match(action, null, scheme, data, categories, "AppLovinBroadcastManager") >= 0) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(c1674b);
                    c1674b.azO = true;
                }
            }
            if (arrayList2 == null) {
                return null;
            }
            Iterator<C1674b> it = arrayList2.iterator();
            while (it.hasNext()) {
                it.next().azO = false;
            }
            return arrayList2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: AT */
    public static void m8401AT() {
        int size;
        C1673a[] c1673aArr;
        while (true) {
            synchronized (azG) {
                ArrayList<C1673a> arrayList = azI;
                size = arrayList.size();
                if (size <= 0) {
                    return;
                }
                c1673aArr = new C1673a[size];
                arrayList.toArray(c1673aArr);
                arrayList.clear();
            }
            for (int i2 = 0; i2 < size; i2++) {
                C1673a c1673a = c1673aArr[i2];
                if (c1673a != null) {
                    for (C1674b c1674b : c1673a.azL) {
                        if (c1674b != null && !c1674b.azP) {
                            c1674b.azN.onReceive(c1673a.azJ, c1673a.azK);
                        }
                    }
                }
            }
        }
    }
}
