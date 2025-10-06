package com.bykv.p106vk.openvk.preload.geckox.p144d;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.amazon.device.ads.DtbConstants;
import com.bykv.p106vk.openvk.preload.geckox.C2031b;
import com.bykv.p106vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.p106vk.openvk.preload.geckox.model.Common;
import com.bykv.p106vk.openvk.preload.geckox.model.ComponentModel;
import com.bykv.p106vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p106vk.openvk.preload.geckox.net.Response;
import com.bykv.p106vk.openvk.preload.geckox.p139a.C2022a;
import com.bykv.p106vk.openvk.preload.geckox.p139a.C2030c;
import com.bykv.p106vk.openvk.preload.geckox.p143c.C2042b;
import com.bykv.p106vk.openvk.preload.geckox.p151e.AbstractC2070a;
import com.bykv.p106vk.openvk.preload.geckox.p154g.C2077a;
import com.bykv.p106vk.openvk.preload.geckox.p155h.C2081b;
import com.bykv.p106vk.openvk.preload.geckox.statistic.C2090c;
import com.bykv.p106vk.openvk.preload.geckox.statistic.model.C2092b;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2093a;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2095c;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2100h;
import com.bykv.p106vk.openvk.preload.geckox.utils.ExecutorC2097e;
import com.bykv.p106vk.openvk.preload.p127a.C1985f;
import com.bykv.p106vk.openvk.preload.p127a.p133c.C1978a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a;
import com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d;
import com.bykv.p106vk.openvk.preload.p135b.InterfaceC2003b;
import java.io.File;
import java.io.FileFilter;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: GetServerChannelVersionInterceptorMulti.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.d.c */
/* loaded from: classes.dex */
public class C2063c extends AbstractC2007d<Map<String, List<Pair<String, Long>>>, List<UpdatePackage>> {

    /* renamed from: g */
    private C2031b f6664g;

    /* renamed from: h */
    private Map<String, Map<String, Object>> f6665h;

    /* renamed from: i */
    private Map<String, List<CheckRequestBodyModel.TargetChannel>> f6666i;

    /* renamed from: j */
    private AbstractC2070a f6667j;

    /* renamed from: k */
    private String f6668k;

    /* renamed from: l */
    private C2092b f6669l = new C2092b();

    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    public final void mo10928a(Object... objArr) {
        super.mo10928a(objArr);
        this.f6664g = (C2031b) objArr[0];
        this.f6665h = (Map) objArr[1];
        this.f6666i = (Map) objArr[2];
        this.f6667j = (AbstractC2070a) objArr[3];
        this.f6668k = (String) objArr[4];
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Object mo10913a(InterfaceC2003b<List<UpdatePackage>> interfaceC2003b, Map<String, List<Pair<String, Long>>> map) throws Throwable {
        List<Pair<String, C2077a>> list;
        char c2 = 2;
        char c3 = 0;
        char c4 = 1;
        C2081b.m11022a("gecko-debug-tag", "start get server channel version[v3]... local channel version:", map);
        Map<String, List<UpdatePackage>> m10994a = m10994a(map);
        C2090c.m11038a(this.f6664g, this.f6669l);
        Iterator<Map.Entry<String, List<UpdatePackage>>> it = m10994a.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<UpdatePackage> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                UpdatePackage next = it2.next();
                long localVersion = next.getLocalVersion();
                long version = next.getVersion();
                if (version < localVersion) {
                    Object[] objArr = new Object[5];
                    objArr[c3] = next.getChannel();
                    objArr[c4] = "rollback：";
                    objArr[c2] = Long.valueOf(localVersion);
                    objArr[3] = "->";
                    objArr[4] = Long.valueOf(version);
                    C2081b.m11022a("gecko-debug-tag", objArr);
                    File[] listFiles = new File(this.f6664g.f6612p, next.getAccessKey() + File.separator + next.getChannel()).listFiles(new FileFilter() { // from class: com.bykv.vk.openvk.preload.geckox.d.c.1
                        @Override // java.io.FileFilter
                        public final boolean accept(File file) {
                            return file.isDirectory();
                        }
                    });
                    if (listFiles == null || listFiles.length == 0) {
                        c2 = 2;
                        c4 = 1;
                        c3 = 0;
                    } else {
                        int length = listFiles.length;
                        int i2 = 0;
                        while (i2 < length) {
                            File file = listFiles[i2];
                            try {
                                long parseLong = Long.parseLong(file.getName());
                                if (parseLong > version) {
                                    final File file2 = new File(file.getParent(), file.getName() + "--pending-delete");
                                    file.renameTo(file2);
                                    ExecutorC2097e.m11064a().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.d.c.2
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C2095c.m11060a(file2);
                                        }
                                    });
                                } else if (parseLong == version) {
                                    it2.remove();
                                }
                            } catch (Exception unused) {
                            }
                            i2++;
                            c2 = 2;
                            c4 = 1;
                            c3 = 0;
                        }
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, List<UpdatePackage>>> it3 = m10994a.entrySet().iterator();
        while (it3.hasNext()) {
            arrayList.addAll(it3.next().getValue());
        }
        Object obj = null;
        try {
            list = m10998c(arrayList);
            try {
                obj = interfaceC2003b.mo10917a((InterfaceC2003b<List<UpdatePackage>>) arrayList);
                m10997b(list);
                C2081b.m11022a("gecko-debug-tag", "all channel update finished");
            } catch (Throwable th) {
                th = th;
                try {
                    C2081b.m11023b("gecko-debug-tag", "filterChannel:", th);
                    m10997b(list);
                    C2081b.m11022a("gecko-debug-tag", "all channel update finished");
                    m10995a(arrayList);
                    return obj;
                } catch (Throwable th2) {
                    m10997b(list);
                    C2081b.m11022a("gecko-debug-tag", "all channel update finished");
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            list = null;
        }
        m10995a(arrayList);
        return obj;
    }

    /* renamed from: a */
    private void m10995a(List<UpdatePackage> list) {
        if (list.isEmpty()) {
            return;
        }
        for (UpdatePackage updatePackage : list) {
            C2030c.m10958a(new File(new File(this.f6664g.f6612p, updatePackage.getAccessKey()), updatePackage.getChannel()).getAbsolutePath());
        }
    }

    /* renamed from: b */
    private static void m10997b(List<Pair<String, C2077a>> list) {
        if (list == null) {
            return;
        }
        Iterator<Pair<String, C2077a>> it = list.iterator();
        while (it.hasNext()) {
            try {
                ((C2077a) it.next().second).m11012a();
            } catch (Exception e2) {
                C2081b.m11023b("gecko-debug-tag", "releaseLock:", e2);
            }
        }
    }

    /* renamed from: c */
    private List<Pair<String, C2077a>> m10998c(List<UpdatePackage> list) {
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (UpdatePackage updatePackage : list) {
            try {
                File file = new File(new File(this.f6664g.f6612p, updatePackage.getAccessKey()), updatePackage.getChannel());
                if (file.isFile()) {
                    C2095c.m11060a(file);
                }
                if (!file.mkdirs() && !file.isDirectory()) {
                    C2081b.m11022a("gecko-debug-tag", "can not create channel dir：", file.getAbsolutePath());
                    throw new RuntimeException("can not create channel dir:" + file.getAbsolutePath());
                }
                C2077a m11011a = C2077a.m11011a(file.getAbsolutePath() + File.separator + "update.lock");
                if (m11011a != null) {
                    arrayList.add(new Pair(updatePackage.getChannel(), m11011a));
                    arrayList2.add(updatePackage);
                } else {
                    AbstractC2070a abstractC2070a = this.f6667j;
                    updatePackage.getChannel();
                }
            } catch (Exception e2) {
                C2081b.m11023b("gecko-debug-tag", "filterChannel:", e2);
                updatePackage.getChannel();
                AbstractC2070a abstractC2070a2 = this.f6667j;
            }
        }
        list.clear();
        list.addAll(arrayList2);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private Map<String, List<UpdatePackage>> m10994a(Map<String, List<Pair<String, Long>>> map) throws Exception {
        Object m10895a;
        String m10996b = m10996b(map);
        String str = DtbConstants.HTTPS + this.f6664g.f6609m + "/gecko/server/v3/package";
        try {
            this.f6669l.f6772f = C2100h.m11067a(this.f6664g.f6597a);
            Response doPost = this.f6664g.f6602f.doPost(str, m10996b);
            this.f6669l.f6773g = doPost.code;
            this.f6669l.f6770d = doPost.msg;
            C2092b c2092b = this.f6669l;
            Map<String, String> map2 = doPost.headers;
            String str2 = "";
            if (map2 != null && !map2.isEmpty()) {
                String str3 = map2.get("x-tt-logid");
                if (TextUtils.isEmpty(str3)) {
                    str3 = map2.get("X-Tt-Logid");
                    if (TextUtils.isEmpty(str3)) {
                        String str4 = map2.get("X-TT-LOGID");
                        if (!TextUtils.isEmpty(str4)) {
                            str2 = str4;
                        }
                    }
                }
                str2 = str3;
            }
            c2092b.f6771e = str2;
            if (doPost.code == 200) {
                String str5 = doPost.body;
                C2081b.m11022a("gecko-debug-tag", "response:", str5);
                try {
                    Type type = new C1978a<com.bykv.p106vk.openvk.preload.geckox.model.Response<ComponentModel>>() { // from class: com.bykv.vk.openvk.preload.geckox.d.c.3
                    }.f6428c;
                    C1985f c1985f = C2042b.m10991a().f6653a;
                    if (str5 == null) {
                        m10895a = null;
                    } else {
                        C1980a c1980a = new C1980a(new StringReader(str5));
                        c1980a.f6437a = c1985f.f6484j;
                        m10895a = c1985f.m10895a(c1980a, type);
                        C1985f.m10889a(m10895a, c1980a);
                    }
                    com.bykv.p106vk.openvk.preload.geckox.model.Response response = (com.bykv.p106vk.openvk.preload.geckox.model.Response) m10895a;
                    if (response.status == 0) {
                        if (response.data == 0) {
                            this.f6669l.f6770d = "check update error：response.data==null";
                            C2090c.m11038a(this.f6664g, this.f6669l);
                            throw new a("check update error：response.data==null");
                        }
                        C2022a.m10949a(this.f6664g.f6597a, ((ComponentModel) response.data).getUniversalStrategies(), this.f6664g.f6612p, this.f6667j);
                        Map<String, List<UpdatePackage>> packages = ((ComponentModel) response.data).getPackages();
                        if (packages == null || packages.isEmpty()) {
                            C2022a.m10950a(this.f6664g);
                            return new HashMap();
                        }
                        for (String str6 : this.f6664g.f6603g) {
                            List<UpdatePackage> list = packages.get(str6);
                            if (list != null && !list.isEmpty()) {
                                for (UpdatePackage updatePackage : list) {
                                    updatePackage.setAccessKey(str6);
                                    updatePackage.setLocalVersion(m10993a(map.get(str6), updatePackage.getChannel()));
                                }
                            }
                        }
                        return packages;
                    }
                    if (response.status == 2000) {
                        C2022a.m10950a(this.f6664g);
                        return new HashMap();
                    }
                    String str7 = "check update error，unknow status code，response.status：" + response.status;
                    this.f6669l.f6770d = str7;
                    C2090c.m11038a(this.f6664g, this.f6669l);
                    throw new a(str7);
                } catch (Throwable th) {
                    this.f6669l.f6770d = "json parse failed：" + th.getMessage();
                    C2090c.m11038a(this.f6664g, this.f6669l);
                    throw new b("json parse failed：" + str5 + " caused by:" + th.getMessage(), th);
                }
            }
            throw new NetworkErrorException("net work get failed, code: " + doPost.code + ", url:" + str);
        } catch (Exception e2) {
            C2090c.m11038a(this.f6664g, this.f6669l);
            throw new c("request failed：url:" + str + ", caused by:" + e2.getMessage(), e2);
        }
    }

    /* renamed from: a */
    private static long m10993a(List<Pair<String, Long>> list, String str) {
        for (Pair<String, Long> pair : list) {
            if (((String) pair.first).equals(str)) {
                return ((Long) pair.second).longValue();
            }
        }
        return 0L;
    }

    /* renamed from: b */
    private String m10996b(Map<String, List<Pair<String, Long>>> map) {
        List<CheckRequestBodyModel.TargetChannel> list;
        CheckRequestBodyModel checkRequestBodyModel = new CheckRequestBodyModel();
        Context context = this.f6664g.f6597a;
        checkRequestBodyModel.setCommon(new Common(this.f6664g.f6606j.longValue(), this.f6664g.f6607k, this.f6664g.f6608l, C2093a.m11055b(context), C2100h.m11067a(context), this.f6664g.f6611o, this.f6664g.f6610n));
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<Pair<String, Long>>> entry : map.entrySet()) {
            HashMap hashMap2 = new HashMap();
            for (Pair<String, Long> pair : entry.getValue()) {
                CheckRequestBodyModel.LocalChannel localChannel = new CheckRequestBodyModel.LocalChannel();
                localChannel.localVersion = (Long) pair.second;
                hashMap2.put(pair.first, localChannel);
            }
            hashMap.put(entry.getKey(), hashMap2);
        }
        try {
            C1985f c1985f = C2042b.m10991a().f6653a;
            this.f6669l.f6767a = c1985f.m10896a(hashMap);
            checkRequestBodyModel.setLocal(hashMap);
            HashMap hashMap3 = new HashMap();
            for (String str : this.f6664g.f6603g) {
                CheckRequestBodyModel.Group group = new CheckRequestBodyModel.Group();
                group.groupName = this.f6668k;
                Map<String, List<CheckRequestBodyModel.TargetChannel>> map2 = this.f6666i;
                if (map2 != null && !map2.isEmpty() && (list = this.f6666i.get(str)) != null && !list.isEmpty()) {
                    group.targetChannels = new ArrayList();
                    group.targetChannels.addAll(list);
                }
                hashMap3.put(str, group);
            }
            this.f6669l.f6768b = c1985f.m10896a(hashMap3);
            checkRequestBodyModel.setDeployments(hashMap3);
            Map<String, Map<String, Object>> map3 = this.f6665h;
            if (map3 != null) {
                this.f6669l.f6769c = c1985f.m10896a(map3);
                checkRequestBodyModel.setCustom(this.f6665h);
            }
            return c1985f.m10896a(checkRequestBodyModel);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* compiled from: GetServerChannelVersionInterceptorMulti.java */
    /* renamed from: com.bykv.vk.openvk.preload.geckox.d.c$c */
    public static class c extends RuntimeException {
        c(String str, Throwable th) {
            super(str, th);
        }
    }

    /* compiled from: GetServerChannelVersionInterceptorMulti.java */
    /* renamed from: com.bykv.vk.openvk.preload.geckox.d.c$b */
    public static class b extends RuntimeException {
        b(String str, Throwable th) {
            super(str, th);
        }
    }

    /* compiled from: GetServerChannelVersionInterceptorMulti.java */
    /* renamed from: com.bykv.vk.openvk.preload.geckox.d.c$a */
    public static class a extends RuntimeException {
        a(String str) {
            super(str);
        }
    }
}
