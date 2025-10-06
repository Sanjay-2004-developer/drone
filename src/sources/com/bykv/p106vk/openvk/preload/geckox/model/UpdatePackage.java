package com.bykv.p106vk.openvk.preload.geckox.model;

import com.applovin.sdk.AppLovinEventTypes;
import com.bykv.p106vk.openvk.preload.p127a.p128a.InterfaceC1943c;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes.dex */
public class UpdatePackage {
    private String accessKey;

    @InterfaceC1943c(m10722a = "channel")
    private String channel;

    @InterfaceC1943c(m10722a = "channel_index")
    private int channelIndex;

    @InterfaceC1943c(m10722a = AppLovinEventTypes.USER_VIEWED_CONTENT)
    private Content content;

    @InterfaceC1943c(m10722a = "group_name")
    private String groupName;
    private long localVersion;

    @InterfaceC1943c(m10722a = "package_type")
    private int packageType;

    @InterfaceC1943c(m10722a = "package_version")
    private long version;

    public static final class FileType {
        public static final int COMPRESSED_FILE = 0;
        public static final int MY_ARCHIVE_FILE = 2;
        public static final int UNCOMPRESSED_FILE = 1;
    }

    public String getAccessKey() {
        return this.accessKey;
    }

    public void setAccessKey(String str) {
        this.accessKey = str;
    }

    public UpdatePackage() {
    }

    public UpdatePackage(long j2, String str, Package r4, Package r5) {
        this.version = j2;
        this.channel = str;
        Content content = new Content();
        this.content = content;
        content.fullPackage = r4;
        this.content.patch = r5;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public void setGroupName(String str) {
        this.groupName = str;
    }

    public int getChannelIndex() {
        return this.channelIndex;
    }

    public void setChannelIndex(int i2) {
        this.channelIndex = i2;
    }

    public long getLocalVersion() {
        return this.localVersion;
    }

    public void setLocalVersion(long j2) {
        this.localVersion = j2;
    }

    public long getVersion() {
        return this.version;
    }

    public void setVersion(long j2) {
        this.version = j2;
    }

    public String getChannel() {
        return this.channel;
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public Package getFullPackage() {
        return this.content.fullPackage;
    }

    public void setFullPackage(Package r2) {
        this.content.fullPackage = r2;
    }

    public Package getPatch() {
        return this.content.patch;
    }

    public void setPatch(Package r2) {
        this.content.patch = r2;
    }

    public Strategy getStrategy() {
        return this.content.strategy;
    }

    public void setStrategy(Strategy strategy) {
        this.content.strategy = strategy;
    }

    public boolean isFullUpdate() {
        return getFullPackage() != null && getFullPackage().getUrlList().size() > 0;
    }

    public boolean isPatchUpdate() {
        return getPatch() != null && getPatch().getUrlList().size() > 0;
    }

    public int getPackageType() {
        return this.packageType;
    }

    public String toString() {
        return "UpdatePackage{version=" + this.version + ", channel='" + this.channel + "', content=" + this.content + ", packageType=" + this.packageType + AbstractJsonLexerKt.END_OBJ;
    }

    public static class Package {

        /* renamed from: id */
        @InterfaceC1943c(m10722a = "id")
        long f6724id;

        @InterfaceC1943c(m10722a = "size")
        long length;

        @InterfaceC1943c(m10722a = "md5")
        String md5;

        @Deprecated
        String url;

        @InterfaceC1943c(m10722a = "url_list")
        List<String> urlList;

        public Package() {
        }

        public Package(int i2, List<String> list, String str) {
            this.f6724id = i2;
            this.urlList = list;
            this.md5 = str;
        }

        public long getId() {
            return this.f6724id;
        }

        public void setId(int i2) {
            this.f6724id = i2;
        }

        public String getUrl() {
            return this.url;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public String getMd5() {
            return this.md5;
        }

        public void setMd5(String str) {
            this.md5 = str;
        }

        public long getLength() {
            return this.length;
        }

        public List<String> getUrlList() {
            return this.urlList;
        }

        public void setUrlList(List<String> list) {
            this.urlList = list;
        }

        public String toString() {
            return "Package{url='" + this.url + "', md5='" + this.md5 + "'}";
        }
    }

    public static class Content {

        @InterfaceC1943c(m10722a = "package")
        private Package fullPackage;

        @InterfaceC1943c(m10722a = "patch")
        private Package patch;

        @InterfaceC1943c(m10722a = "strategies")
        private Strategy strategy;
    }

    public static class Strategy {

        @InterfaceC1943c(m10722a = "del_if_download_failed")
        private boolean deleteIfFail;

        @InterfaceC1943c(m10722a = "del_old_pkg_before_download")
        private boolean deleteOldPackageBeforeDownload;

        @InterfaceC1943c(m10722a = "need_unzip")
        private boolean needUnzip;

        public Strategy(int i2) {
            this.deleteIfFail = i2 == 1;
        }

        public boolean isDeleteIfFail() {
            return this.deleteIfFail;
        }

        public void setDeleteIfFail(boolean z) {
            this.deleteIfFail = z;
        }

        public boolean isDeleteOldPackageBeforeDownload() {
            return this.deleteOldPackageBeforeDownload;
        }

        public void setDeleteOldPackageBeforeDownload(boolean z) {
            this.deleteOldPackageBeforeDownload = z;
        }

        public boolean isNeedUnzip() {
            return this.needUnzip;
        }

        public void setNeedUnzip(boolean z) {
            this.needUnzip = z;
        }
    }
}
