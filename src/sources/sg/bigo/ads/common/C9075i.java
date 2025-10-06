package sg.bigo.ads.common;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sg.bigo.ads.common.InterfaceC9038d;
import sg.bigo.ads.common.utils.C9126k;

/* renamed from: sg.bigo.ads.common.i */
/* loaded from: classes4.dex */
public final class C9075i {
    /* renamed from: a */
    public static int m30498a(Parcel parcel, int i2) {
        return parcel.dataAvail() > 0 ? parcel.readInt() : i2;
    }

    /* renamed from: a */
    public static long m30499a(Parcel parcel, long j2) {
        return parcel.dataAvail() > 0 ? parcel.readLong() : j2;
    }

    /* renamed from: a */
    public static String m30500a(Parcel parcel, String str) {
        return parcel.dataAvail() > 0 ? parcel.readString() : str;
    }

    /* renamed from: a */
    public static <T extends InterfaceC9038d> List<T> m30501a(Parcel parcel, InterfaceC9038d.a<T> aVar) {
        ArrayList arrayList = new ArrayList();
        if (parcel.dataAvail() <= 0) {
            return arrayList;
        }
        for (int readInt = parcel.readInt(); readInt > 0; readInt--) {
            InterfaceC9038d m30509b = m30509b(parcel, aVar);
            if (m30509b != null) {
                arrayList.add(m30509b);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static <T extends InterfaceC9038d> Map<String, T> m30502a(Parcel parcel, InterfaceC9038d.a<T> aVar, Map<String, T> map) {
        String readString;
        if (parcel.dataAvail() > 0) {
            map = new HashMap<>();
            if (parcel.dataAvail() > 0) {
                for (int readInt = parcel.readInt(); readInt > 0; readInt--) {
                    T mo29980a = aVar != null ? aVar.mo29980a() : null;
                    if (m30511b(parcel, mo29980a) && (readString = parcel.readString()) != null && mo29980a != null) {
                        map.put(readString, mo29980a);
                    }
                }
            }
        }
        return map;
    }

    /* renamed from: a */
    public static <K extends InterfaceC9038d, V extends InterfaceC9038d> Map<K, V> m30503a(Parcel parcel, InterfaceC9038d.a<K> aVar, InterfaceC9038d.a<V> aVar2) {
        HashMap hashMap = new HashMap();
        if (parcel.dataAvail() <= 0) {
            return hashMap;
        }
        for (int readInt = parcel.readInt(); readInt > 0; readInt--) {
            InterfaceC9038d m30509b = m30509b(parcel, aVar);
            InterfaceC9038d m30509b2 = m30509b(parcel, aVar2);
            if (m30509b != null && m30509b2 != null) {
                hashMap.put(m30509b, m30509b2);
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static <T extends InterfaceC9038d> void m30504a(Parcel parcel, Collection<T> collection) {
        int size = collection == null ? 0 : collection.size();
        parcel.writeInt(size);
        if (size == 0) {
            return;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            m30506a(parcel, it.next());
        }
    }

    /* renamed from: a */
    public static <K extends InterfaceC9038d, V extends InterfaceC9038d> void m30505a(Parcel parcel, Map<K, V> map) {
        int size = map == null ? 0 : map.size();
        parcel.writeInt(size);
        if (size == 0) {
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();
            m30506a(parcel, key);
            m30506a(parcel, value);
        }
    }

    /* renamed from: a */
    public static <T extends InterfaceC9038d> void m30506a(Parcel parcel, T t) {
        if (t == null) {
            parcel.writeInt(0);
            return;
        }
        Parcel obtain = Parcel.obtain();
        t.mo29440a(obtain);
        byte[] marshall = obtain.marshall();
        parcel.writeInt(marshall.length);
        parcel.writeByteArray(marshall);
    }

    /* renamed from: a */
    public static void m30507a(Parcel parcel, boolean z) {
        parcel.writeInt(z ? 1 : 0);
    }

    /* renamed from: b */
    public static <K extends InterfaceC9038d, V extends InterfaceC9038d> Map<K, List<V>> m30508b(Parcel parcel, InterfaceC9038d.a<K> aVar, InterfaceC9038d.a<V> aVar2) {
        HashMap hashMap = new HashMap();
        if (parcel.dataAvail() <= 0) {
            return hashMap;
        }
        for (int readInt = parcel.readInt(); readInt > 0; readInt--) {
            InterfaceC9038d m30509b = m30509b(parcel, aVar);
            List m30501a = m30501a(parcel, aVar2);
            if (m30509b != null && !C9126k.m30750a((Collection) m30501a)) {
                hashMap.put(m30509b, m30501a);
            }
        }
        return hashMap;
    }

    /* renamed from: b */
    public static <T extends InterfaceC9038d> T m30509b(Parcel parcel, InterfaceC9038d.a<T> aVar) {
        if (parcel.dataAvail() <= 0) {
            return null;
        }
        int readInt = parcel.readInt();
        if (readInt != 0 && readInt <= parcel.dataAvail()) {
            byte[] bArr = new byte[readInt];
            parcel.readByteArray(bArr);
            r1 = aVar != null ? aVar.mo29980a() : null;
            if (r1 != null) {
                Parcel obtain = Parcel.obtain();
                obtain.unmarshall(bArr, 0, readInt);
                obtain.setDataPosition(0);
                r1.mo29442b(obtain);
            }
        }
        return r1;
    }

    /* renamed from: b */
    public static <K extends InterfaceC9038d, V extends InterfaceC9038d> void m30510b(Parcel parcel, Map<K, List<V>> map) {
        int size = map == null ? 0 : map.size();
        parcel.writeInt(size);
        if (size == 0) {
            return;
        }
        for (Map.Entry<K, List<V>> entry : map.entrySet()) {
            m30506a(parcel, entry.getKey());
            m30504a(parcel, entry.getValue());
        }
    }

    /* renamed from: b */
    public static <T extends InterfaceC9038d> boolean m30511b(Parcel parcel, T t) {
        int readInt;
        if (parcel.dataAvail() <= 0 || (readInt = parcel.readInt()) == 0 || readInt > parcel.dataAvail()) {
            return false;
        }
        byte[] bArr = new byte[readInt];
        parcel.readByteArray(bArr);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, readInt);
        obtain.setDataPosition(0);
        if (t == null) {
            return true;
        }
        t.mo29442b(obtain);
        return true;
    }

    /* renamed from: b */
    public static boolean m30512b(Parcel parcel, boolean z) {
        return parcel.dataAvail() > 0 ? parcel.readInt() != 0 : z;
    }
}
