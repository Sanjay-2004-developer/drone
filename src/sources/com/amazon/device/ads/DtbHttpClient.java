package com.amazon.device.ads;

import com.ironsource.sdk.constants.C7198a;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes.dex */
class DtbHttpClient {
    private String message;
    private int responseCode;
    private String url;
    private boolean secure = true;
    private boolean isQueryParamsEnabled = false;
    private String response = null;
    private HashMap<String, Object> params = new HashMap<>();
    private HashMap<String, Object> headers = new HashMap<>();

    private enum HTTPMethod {
        POST,
        GET
    }

    protected String getResponse() {
        return this.response;
    }

    protected String getErrorMessage() {
        return this.message;
    }

    protected int getResponseCode() {
        return this.responseCode;
    }

    protected DtbHttpClient(String str) {
        this.url = str;
    }

    protected void addParam(String str, String str2) {
        this.params.put(str, str2);
    }

    protected void addHeader(String str, String str2) {
        this.headers.put(str, str2);
    }

    protected HashMap<String, Object> getParams() {
        return this.params;
    }

    protected void setParams(HashMap<String, Object> hashMap) {
        this.params = hashMap;
    }

    protected HashMap<String, Object> getHeaders() {
        return this.headers;
    }

    protected void setHeaders(HashMap<String, Object> hashMap) {
        this.headers = hashMap;
    }

    protected String getUrl() {
        return this.url;
    }

    protected void setUrl(String str) {
        this.url = str;
    }

    public void setUseSecure(boolean z) {
        this.secure = z;
    }

    public void enableQueryParams() {
        this.isQueryParamsEnabled = true;
    }

    protected void executePOST(int i2) throws JSONException, IOException {
        URL url;
        StringBuilder sb = new StringBuilder();
        sb.append(this.secure ? DtbConstants.HTTPS : "http://");
        sb.append(this.url);
        String sb2 = sb.toString();
        DtbLog.debug("POST URL:" + sb2);
        if (this.isQueryParamsEnabled) {
            String queryParams = getQueryParams();
            DtbLog.debug("with query params:[" + queryParams + C7198a.i.f17669e);
            url = new URL(sb2 + queryParams);
        } else {
            url = new URL(sb2);
        }
        executeRequest(HTTPMethod.POST, url, i2);
    }

    public boolean isHttpStatusCodeOK() {
        return this.responseCode == 200;
    }

    private String getQueryParams() {
        if (this.params.isEmpty()) {
            return "";
        }
        String str = "?";
        for (String str2 : this.params.keySet()) {
            if (this.params.get(str2) != null) {
                String str3 = str2 + C7198a.i.f17663b + DtbCommonUtils.getURLEncodedString(this.params.get(str2).toString());
                str = str.length() > 1 ? str + C7198a.i.f17665c + str3 : str + str3;
            }
        }
        return str;
    }

    private String getParamsAsJsonString() throws JSONException {
        return DtbCommonUtils.getParamsAsJsonString(this.params);
    }

    protected void executeGET(int i2) throws JSONException, IOException {
        String queryParams = getQueryParams();
        String str = this.url;
        String str2 = DtbConstants.HTTPS;
        if (!str.startsWith(DtbConstants.HTTPS) && !this.url.startsWith("http://")) {
            StringBuilder sb = new StringBuilder();
            if (!this.secure) {
                str2 = "http://";
            }
            sb.append(str2);
            sb.append(this.url);
            str = sb.toString();
        }
        DtbLog.debug("GET URL:" + str);
        DtbLog.debug("with params: " + queryParams);
        executeRequest(HTTPMethod.GET, new URL(str + queryParams), i2);
    }

    private void executeRequest(HTTPMethod hTTPMethod, URL url, int i2) throws JSONException, IOException {
        InputStream inputStream;
        HttpURLConnection createDefaultConnection = createDefaultConnection(url, i2);
        StringBuilder sb = new StringBuilder();
        for (String str : this.headers.keySet()) {
            String obj = this.headers.get(str) != null ? this.headers.get(str).toString() : "";
            createDefaultConnection.setRequestProperty(str, obj);
            sb.append(str + ":" + obj + " ");
        }
        DtbLog.debug("with headers:[" + sb.toString() + C7198a.i.f17669e);
        if (hTTPMethod == HTTPMethod.POST) {
            createDefaultConnection.setDoOutput(true);
            if (!this.isQueryParamsEnabled && !this.params.isEmpty()) {
                createDefaultConnection.setRequestProperty("content-type", "application/json; charset=utf-8");
                String paramsAsJsonString = getParamsAsJsonString();
                DtbLog.debug("with json params:[" + paramsAsJsonString + C7198a.i.f17669e);
                OutputStream outputStream = createDefaultConnection.getOutputStream();
                outputStream.write(paramsAsJsonString.getBytes());
                outputStream.flush();
                outputStream.close();
            }
        }
        try {
            try {
                inputStream = createDefaultConnection.getInputStream();
            } catch (Exception e2) {
                this.response = null;
                DtbLog.debug("Error while connecting to remote server: " + createDefaultConnection.getURL().toString() + " with error:" + e2.getMessage());
            }
            if (inputStream == null) {
                return;
            }
            this.responseCode = createDefaultConnection.getResponseCode();
            this.message = createDefaultConnection.getResponseMessage();
            this.response = convertStreamToString(inputStream);
            inputStream.close();
            DtbLog.debug("Response :" + this.response);
        } finally {
            createDefaultConnection.disconnect();
        }
    }

    private HttpURLConnection createDefaultConnection(URL url, int i2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(1000);
        httpURLConnection.setReadTimeout(i2);
        return httpURLConnection;
    }

    private static String convertStreamToString(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        sb.append(readLine + "\n");
                    }
                } catch (IOException e2) {
                    DtbLog.debug("Error converting stream to string. Ex=" + e2);
                }
                try {
                    break;
                } catch (IOException unused) {
                }
            } finally {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
            }
        }
        return sb.toString();
    }
}
