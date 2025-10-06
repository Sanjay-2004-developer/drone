package com.inuker.bluetooth.library.search;

import android.os.Parcel;
import android.os.Parcelable;
import com.inuker.bluetooth.library.utils.BluetoothUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class SearchRequest implements Parcelable {
    public static final Parcelable.Creator<SearchRequest> CREATOR = new Parcelable.Creator<SearchRequest>() { // from class: com.inuker.bluetooth.library.search.SearchRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchRequest createFromParcel(Parcel parcel) {
            return new SearchRequest(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchRequest[] newArray(int i2) {
            return new SearchRequest[i2];
        }
    };
    private List<SearchTask> tasks;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeTypedList(this.tasks);
    }

    public SearchRequest() {
    }

    protected SearchRequest(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        this.tasks = arrayList;
        parcel.readTypedList(arrayList, SearchTask.CREATOR);
    }

    public List<SearchTask> getTasks() {
        return this.tasks;
    }

    public void setTasks(List<SearchTask> list) {
        this.tasks = list;
    }

    public static class Builder {
        private List<SearchTask> tasks = new ArrayList();

        public Builder searchBluetoothLeDevice(int i2) {
            if (BluetoothUtils.isBleSupported()) {
                SearchTask searchTask = new SearchTask();
                searchTask.setSearchType(2);
                searchTask.setSearchDuration(i2);
                this.tasks.add(searchTask);
            }
            return this;
        }

        public Builder searchBluetoothLeDevice(int i2, int i3) {
            for (int i4 = 0; i4 < i3; i4++) {
                searchBluetoothLeDevice(i2);
            }
            return this;
        }

        public Builder searchBluetoothClassicDevice(int i2) {
            SearchTask searchTask = new SearchTask();
            searchTask.setSearchType(1);
            searchTask.setSearchDuration(i2);
            this.tasks.add(searchTask);
            return this;
        }

        public Builder searchBluetoothClassicDevice(int i2, int i3) {
            for (int i4 = 0; i4 < i3; i4++) {
                searchBluetoothClassicDevice(i2);
            }
            return this;
        }

        public SearchRequest build() {
            SearchRequest searchRequest = new SearchRequest();
            searchRequest.setTasks(this.tasks);
            return searchRequest;
        }
    }
}
