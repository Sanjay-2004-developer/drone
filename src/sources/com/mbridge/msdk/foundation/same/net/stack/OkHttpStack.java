package com.mbridge.msdk.foundation.same.net.stack;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.AbstractC7667j;
import com.mbridge.msdk.foundation.same.net.C7632a;
import com.mbridge.msdk.foundation.same.net.dns.MBDns;
import com.mbridge.msdk.foundation.same.net.p348d.C7642b;
import com.mbridge.msdk.foundation.same.net.p350f.C7652b;
import com.mbridge.msdk.foundation.same.net.stack.C7675c;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.p312c.C7351c;
import com.mbridge.msdk.thrid.okhttp.Call;
import com.mbridge.msdk.thrid.okhttp.Connection;
import com.mbridge.msdk.thrid.okhttp.EventListener;
import com.mbridge.msdk.thrid.okhttp.Headers;
import com.mbridge.msdk.thrid.okhttp.MediaType;
import com.mbridge.msdk.thrid.okhttp.OkHttpClient;
import com.mbridge.msdk.thrid.okhttp.Protocol;
import com.mbridge.msdk.thrid.okhttp.Request;
import com.mbridge.msdk.thrid.okhttp.RequestBody;
import com.mbridge.msdk.thrid.okhttp.Response;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class OkHttpStack implements InterfaceC7674b {
    private final OkHttpClient mClient = C7675c.a.f20856a.m25911b();

    private static void setConnectionParametersForRequest(Request.Builder builder, AbstractC7667j<?> abstractC7667j) throws IOException {
        switch (abstractC7667j.m25860a()) {
            case 0:
                builder.get();
                return;
            case 1:
                builder.post(createRequestBody(abstractC7667j));
                return;
            case 2:
                builder.put(createRequestBody(abstractC7667j));
                return;
            case 3:
                builder.delete();
                return;
            case 4:
                builder.head();
                return;
            case 5:
                builder.method("OPTIONS", null);
                return;
            case 6:
                builder.method("TRACE", null);
                return;
            case 7:
                builder.patch(createRequestBody(abstractC7667j));
                return;
            default:
                throw new IllegalStateException("Unknown method type.");
        }
    }

    private static RequestBody createRequestBody(AbstractC7667j abstractC7667j) {
        byte[] mo25808f = abstractC7667j.mo25808f();
        if (mo25808f == null) {
            return null;
        }
        return RequestBody.create((MediaType) null, mo25808f);
    }

    @Override // com.mbridge.msdk.foundation.same.net.stack.InterfaceC7674b
    public C7652b performRequest(AbstractC7667j<?> abstractC7667j) throws IOException {
        int m25876i = abstractC7667j.m25876i();
        int m25877j = abstractC7667j.m25877j();
        int m25878k = abstractC7667j.m25878k();
        int m25879l = abstractC7667j.m25879l();
        int m25880m = abstractC7667j.m25880m();
        if (m25877j == 0) {
            m25877j = m25876i;
        }
        if (m25878k == 0) {
            m25878k = m25876i;
        }
        if (m25879l != 0) {
            m25876i = m25879l;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Protocol.HTTP_1_1);
        arrayList.add(Protocol.HTTP_2);
        OkHttpClient.Builder eventListener = this.mClient.newBuilder().protocols(arrayList).readTimeout(m25878k, TimeUnit.MILLISECONDS).connectTimeout(m25877j, TimeUnit.MILLISECONDS).writeTimeout(m25876i, TimeUnit.MILLISECONDS).eventListener(new DefaultEventListener(abstractC7667j.m25870b()));
        if (m25880m > 0) {
            eventListener.callTimeout(m25880m, TimeUnit.MILLISECONDS);
        }
        eventListener.dns(new MBDns());
        StringBuilder sb = new StringBuilder("connectTimeout: ");
        sb.append(m25877j);
        sb.append(" readTimeout: ");
        sb.append(m25878k);
        sb.append(" writeTimeout: ");
        sb.append(m25876i);
        sb.append(" callTimeout: ");
        sb.append(m25880m == 0 ? "not set" : Integer.valueOf(m25880m));
        C7712aa.m26192a("OkHttpStack", sb.toString());
        Request.Builder builder = new Request.Builder();
        for (Map.Entry<String, String> entry : abstractC7667j.m25874e().entrySet()) {
            builder.addHeader(entry.getKey(), entry.getValue());
        }
        setConnectionParametersForRequest(builder, abstractC7667j);
        Response execute = eventListener.build().newCall(builder.url(abstractC7667j.m25870b()).build()).execute();
        Headers headers = execute.headers();
        ArrayList arrayList2 = new ArrayList();
        int size = headers.size();
        for (int i2 = 0; i2 < size; i2++) {
            String name = headers.name(i2);
            String value = headers.value(i2);
            if (name != null) {
                arrayList2.add(new C7642b(name, value));
            }
        }
        return new C7652b(execute.code(), arrayList2, execute.body().byteStream());
    }

    private static class DefaultEventListener extends EventListener {
        private long callDuring;
        private long callStart;
        private long connectDuring;
        private String connectErrorMessage;
        private long connectStart;
        private long connectionDuring;
        private long connectionStart;
        private long dnsDuring;
        private String dnsResult;
        private long dnsStart;
        private String hostName;
        private C7675c.b httpStatus;
        private boolean isReportHttpStatus;
        private String method;

        public DefaultEventListener(String str) {
            try {
                boolean m25910a = C7675c.m25908a().m25910a(str);
                this.isReportHttpStatus = m25910a;
                if (m25910a) {
                    this.httpStatus = C7675c.m25908a().m25912c();
                }
            } catch (Exception unused) {
                this.isReportHttpStatus = false;
                this.httpStatus = null;
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.EventListener
        public void callStart(Call call) {
            super.callStart(call);
            try {
                C7632a.m25764a().m25765b();
            } catch (Exception unused) {
            }
            if (!this.isReportHttpStatus || this.httpStatus == null) {
                return;
            }
            this.callStart = System.currentTimeMillis();
            if (call != null) {
                try {
                    this.method = call.request().method();
                } catch (Exception unused2) {
                    this.method = "";
                }
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.EventListener
        public void dnsStart(Call call, String str) {
            super.dnsStart(call, str);
            if (!this.isReportHttpStatus || this.httpStatus == null) {
                return;
            }
            this.dnsStart = System.currentTimeMillis();
        }

        @Override // com.mbridge.msdk.thrid.okhttp.EventListener
        public void dnsEnd(Call call, String str, List<InetAddress> list) {
            super.dnsEnd(call, str, list);
            if (!this.isReportHttpStatus || this.httpStatus == null) {
                return;
            }
            try {
                this.dnsDuring = System.currentTimeMillis() - this.dnsStart;
                if (TextUtils.isEmpty(str)) {
                    this.hostName = "unKnown";
                } else {
                    this.hostName = str;
                }
                if (list != null && list.size() != 0) {
                    InetAddress inetAddress = list.get(0);
                    if (inetAddress != null && !TextUtils.isEmpty(inetAddress.getHostAddress())) {
                        this.dnsResult = inetAddress.getHostAddress();
                        return;
                    }
                    this.dnsResult = "unKnown";
                    return;
                }
                this.dnsResult = "unKnown";
            } catch (Exception e2) {
                C7712aa.m26198d("OkHttpStack", e2.getMessage());
                this.hostName = "";
                this.dnsResult = "";
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.EventListener
        public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
            super.connectStart(call, inetSocketAddress, proxy);
            if (!this.isReportHttpStatus || this.httpStatus == null) {
                return;
            }
            this.connectStart = System.currentTimeMillis();
        }

        @Override // com.mbridge.msdk.thrid.okhttp.EventListener
        public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
            super.connectEnd(call, inetSocketAddress, proxy, protocol);
            if (this.isReportHttpStatus && this.httpStatus != null) {
                this.connectDuring = System.currentTimeMillis() - this.connectStart;
                this.connectErrorMessage = "";
            }
            try {
                C7351c.m24224a().m24228d(call.request().url().host());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.EventListener
        public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
            super.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
            if (this.isReportHttpStatus && this.httpStatus != null) {
                this.connectDuring = System.currentTimeMillis() - this.connectStart;
                this.connectErrorMessage = iOException != null ? iOException.getMessage() : "IO Exception";
            }
            try {
                C7351c.m24224a().m24227c(call.request().url().host());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.EventListener
        public void connectionAcquired(Call call, Connection connection) {
            super.connectionAcquired(call, connection);
            if (!this.isReportHttpStatus || this.httpStatus == null) {
                return;
            }
            this.connectionStart = System.currentTimeMillis();
        }

        @Override // com.mbridge.msdk.thrid.okhttp.EventListener
        public void connectionReleased(Call call, Connection connection) {
            super.connectionReleased(call, connection);
            if (!this.isReportHttpStatus || this.httpStatus == null) {
                return;
            }
            this.connectionDuring = System.currentTimeMillis() - this.connectionStart;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.EventListener
        public void callEnd(Call call) {
            super.callEnd(call);
            try {
                C7632a.m25764a().m25766c();
            } catch (Exception unused) {
            }
            if (!this.isReportHttpStatus || this.httpStatus == null) {
                return;
            }
            try {
                this.callDuring = System.currentTimeMillis() - this.callStart;
                this.httpStatus.f20857a = 0;
                this.httpStatus.f20860d = this.method;
                this.httpStatus.f20858b = this.callDuring;
                this.httpStatus.f20861e = this.hostName;
                this.httpStatus.f20863g = this.dnsDuring;
                this.httpStatus.f20864h = this.dnsResult;
                this.httpStatus.f20865i = this.connectDuring;
                this.httpStatus.f20867k = this.connectionDuring;
                C7675c.m25908a().m25909a(this.httpStatus);
            } catch (Exception e2) {
                C7712aa.m26198d("OkHttpStack", e2.getMessage());
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.EventListener
        public void callFailed(Call call, IOException iOException) {
            super.callFailed(call, iOException);
            try {
                C7632a.m25764a().m25767d();
            } catch (Exception unused) {
            }
            if (!this.isReportHttpStatus || this.httpStatus == null) {
                return;
            }
            try {
                this.callDuring = System.currentTimeMillis() - this.callStart;
                if (!TextUtils.isEmpty(this.connectErrorMessage)) {
                    this.httpStatus.f20857a = 1;
                    this.httpStatus.f20866j = this.connectErrorMessage;
                } else {
                    this.httpStatus.f20857a = 2;
                }
                this.httpStatus.f20859c = iOException != null ? iOException.getMessage() : "IO Exception";
                this.httpStatus.f20858b = this.callDuring;
                this.httpStatus.f20861e = this.hostName;
                this.httpStatus.f20860d = this.method;
                this.httpStatus.f20863g = this.dnsDuring;
                this.httpStatus.f20864h = this.dnsResult;
                this.httpStatus.f20865i = this.connectDuring;
                this.httpStatus.f20867k = this.connectionDuring;
                C7675c.m25908a().m25909a(this.httpStatus);
            } catch (Exception e2) {
                C7712aa.m26198d("OkHttpStack", e2.getMessage());
            }
        }
    }
}
