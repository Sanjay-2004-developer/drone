package com.mbridge.msdk.foundation.same.net.dns;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.p312c.C7351c;
import com.mbridge.msdk.thrid.okhttp.Dns;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public class MBDns implements Dns {
    private static String TAG = "MBDns";

    @Override // com.mbridge.msdk.thrid.okhttp.Dns
    public List<InetAddress> lookup(String str) throws UnknownHostException {
        C7712aa.m26192a(TAG, "host:" + str);
        C7712aa.m26192a(TAG, "host str:" + Arrays.toString(InetAddress.getAllByName(str)));
        try {
            String m24226b = C7351c.m24224a().m24226b(str);
            if (!TextUtils.isEmpty(m24226b)) {
                ArrayList arrayList = new ArrayList(Arrays.asList(InetAddress.getAllByName(m24226b)));
                C7712aa.m26192a(TAG, "ip:" + m24226b);
                return arrayList;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return Dns.SYSTEM.lookup(str);
    }
}
