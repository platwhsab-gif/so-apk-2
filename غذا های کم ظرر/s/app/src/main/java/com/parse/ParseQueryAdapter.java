package com.parse;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.parse.ParseObject;
import com.parse.ParseQuery;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class ParseQueryAdapter<T extends ParseObject> extends BaseAdapter {
    private static final int VIEW_TYPE_ITEM = 0;
    private static final int VIEW_TYPE_NEXT_PAGE = 1;
    private boolean autoload;
    private Context context;
    private int currentPage;
    private WeakHashMap<DataSetObserver, Void> dataSetObservers;
    private boolean hasNextPage;
    private String imageKey;
    private WeakHashMap<ParseImageView, Void> imageViewSet;
    private Integer itemResourceId;
    private List<List<T>> objectPages;
    private List<T> objects;
    private int objectsPerPage;
    private List<OnQueryLoadListener<T>> onQueryLoadListeners;
    private boolean paginationEnabled;
    private Drawable placeholder;
    private QueryFactory<T> queryFactory;
    private String textKey;

    public interface OnQueryLoadListener<T extends ParseObject> {
        void onLoaded(List<T> list, Exception exc);

        void onLoading();
    }

    public interface QueryFactory<T extends ParseObject> {
        ParseQuery<T> create();
    }

    public ParseQueryAdapter(Context context, Class<? extends ParseObject> clazz) {
        this(context, ParseObject.getClassName(clazz));
    }

    public ParseQueryAdapter(Context context, final String className) {
        this(context, new QueryFactory<T>() { // from class: com.parse.ParseQueryAdapter.1
            @Override // com.parse.ParseQueryAdapter.QueryFactory
            public ParseQuery<T> create() {
                ParseQuery<T> query = ParseQuery.getQuery(className);
                query.orderByDescending("createdAt");
                return query;
            }
        });
        if (className == null) {
            throw new RuntimeException("You need to specify a className for the ParseQueryAdapter");
        }
    }

    public ParseQueryAdapter(Context context, Class<? extends ParseObject> clazz, int itemViewResource) {
        this(context, ParseObject.getClassName(clazz), itemViewResource);
    }

    public ParseQueryAdapter(Context context, final String className, int itemViewResource) {
        this(context, new QueryFactory<T>() { // from class: com.parse.ParseQueryAdapter.2
            @Override // com.parse.ParseQueryAdapter.QueryFactory
            public ParseQuery<T> create() {
                ParseQuery<T> query = ParseQuery.getQuery(className);
                query.orderByDescending("createdAt");
                return query;
            }
        }, itemViewResource);
        if (className == null) {
            throw new RuntimeException("You need to specify a className for the ParseQueryAdapter");
        }
    }

    public ParseQueryAdapter(Context context, QueryFactory<T> queryFactory) {
        this(context, queryFactory, (Integer) null);
    }

    public ParseQueryAdapter(Context context, QueryFactory<T> queryFactory, int itemViewResource) {
        this(context, queryFactory, Integer.valueOf(itemViewResource));
    }

    private ParseQueryAdapter(Context context, QueryFactory<T> queryFactory, Integer itemViewResource) {
        this.objectsPerPage = 25;
        this.paginationEnabled = true;
        this.imageViewSet = new WeakHashMap<>();
        this.dataSetObservers = new WeakHashMap<>();
        this.autoload = true;
        this.objects = new ArrayList();
        this.objectPages = new ArrayList();
        this.currentPage = 0;
        this.hasNextPage = true;
        this.onQueryLoadListeners = new ArrayList();
        this.context = context;
        this.queryFactory = queryFactory;
        this.itemResourceId = itemViewResource;
    }

    public Context getContext() {
        return this.context;
    }

    @Override // android.widget.Adapter
    public T getItem(int index) {
        if (index == getPaginationCellRow()) {
            return null;
        }
        return this.objects.get(index);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        return position == getPaginationCellRow() ? 1 : 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public void registerDataSetObserver(DataSetObserver observer) {
        super.registerDataSetObserver(observer);
        this.dataSetObservers.put(observer, null);
        if (this.autoload) {
            loadObjects();
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public void unregisterDataSetObserver(DataSetObserver observer) {
        super.unregisterDataSetObserver(observer);
        this.dataSetObservers.remove(observer);
    }

    public void clear() {
        this.objectPages.clear();
        syncObjectsWithPages();
        notifyDataSetChanged();
        this.currentPage = 0;
    }

    public void loadObjects() {
        loadObjects(0, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void loadObjects(final int i, final boolean z) {
        final ParseQuery<T> parseQueryCreate = this.queryFactory.create();
        if (this.objectsPerPage > 0 && this.paginationEnabled) {
            setPageOnQuery(i, parseQueryCreate);
        }
        notifyOnLoadingListeners();
        if (i >= this.objectPages.size()) {
            this.objectPages.add(i, new ArrayList());
        }
        final Capture capture = new Capture(true);
        parseQueryCreate.findInBackground(new FindCallback<T>() { // from class: com.parse.ParseQueryAdapter.3
            @Override // com.parse.FindCallback
            @SuppressLint({"ShowToast"})
            public void done(List<T> foundObjects, ParseException e) {
                if (parseQueryCreate.getCachePolicy() != ParseQuery.CachePolicy.CACHE_ONLY || e == null || e.getCode() != 120) {
                    if (e != null && (e.getCode() == 100 || e.getCode() != 120)) {
                        ParseQueryAdapter.this.hasNextPage = true;
                    } else if (foundObjects != null) {
                        if (z && ((Boolean) capture.get()).booleanValue()) {
                            ParseQueryAdapter.this.objectPages.clear();
                            ParseQueryAdapter.this.objectPages.add(new ArrayList());
                            ParseQueryAdapter.this.currentPage = i;
                            capture.set(false);
                        }
                        if (i >= ParseQueryAdapter.this.currentPage) {
                            ParseQueryAdapter.this.currentPage = i;
                            ParseQueryAdapter.this.hasNextPage = foundObjects.size() > ParseQueryAdapter.this.objectsPerPage;
                        }
                        if (ParseQueryAdapter.this.paginationEnabled && foundObjects.size() > ParseQueryAdapter.this.objectsPerPage) {
                            foundObjects.remove(ParseQueryAdapter.this.objectsPerPage);
                        }
                        List<T> currentPage = (List) ParseQueryAdapter.this.objectPages.get(i);
                        currentPage.clear();
                        currentPage.addAll(foundObjects);
                        ParseQueryAdapter.this.syncObjectsWithPages();
                        ParseQueryAdapter.this.notifyDataSetChanged();
                    }
                    ParseQueryAdapter.this.notifyOnLoadedListeners(foundObjects, e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncObjectsWithPages() {
        this.objects.clear();
        for (List<T> pageOfObjects : this.objectPages) {
            this.objects.addAll(pageOfObjects);
        }
    }

    public void loadNextPage() {
        loadObjects(this.currentPage + 1, false);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        int count = this.objects.size();
        if (shouldShowPaginationCell()) {
            return count + 1;
        }
        return count;
    }

    public View getItemView(T object, View v, ViewGroup parent) {
        if (v == null) {
            v = getDefaultView(this.context);
        }
        try {
            TextView textView = (TextView) v.findViewById(android.R.id.text1);
            if (textView != null) {
                if (this.textKey == null) {
                    textView.setText(object.getObjectId());
                } else if (object.get(this.textKey) != null) {
                    textView.setText(object.get(this.textKey).toString());
                } else {
                    textView.setText((CharSequence) null);
                }
            }
            if (this.imageKey != null) {
                try {
                    ParseImageView imageView = (ParseImageView) v.findViewById(android.R.id.icon);
                    if (imageView == null) {
                        throw new IllegalStateException("Your object views must have a ParseImageView whose id attribute is 'android.R.id.icon' if an imageKey is specified");
                    }
                    if (!this.imageViewSet.containsKey(imageView)) {
                        this.imageViewSet.put(imageView, null);
                    }
                    imageView.setPlaceholder(this.placeholder);
                    imageView.setParseFile((ParseFile) object.get(this.imageKey));
                    imageView.loadInBackground();
                } catch (ClassCastException ex) {
                    throw new IllegalStateException("Your object views must have a ParseImageView whose id attribute is 'android.R.id.icon'", ex);
                }
            }
            return v;
        } catch (ClassCastException ex2) {
            throw new IllegalStateException("Your object views must have a TextView whose id attribute is 'android.R.id.text1'", ex2);
        }
    }

    public View getNextPageView(View v, ViewGroup parent) {
        if (v == null) {
            v = getDefaultView(this.context);
        }
        TextView textView = (TextView) v.findViewById(android.R.id.text1);
        textView.setText("Load more...");
        return v;
    }

    @Override // android.widget.Adapter
    public final View getView(int position, View convertView, ViewGroup parent) {
        if (getItemViewType(position) != 1) {
            return getItemView(getItem(position), convertView, parent);
        }
        View nextPageView = getNextPageView(convertView, parent);
        nextPageView.setOnClickListener(new View.OnClickListener() { // from class: com.parse.ParseQueryAdapter.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ParseQueryAdapter.this.loadNextPage();
            }
        });
        return nextPageView;
    }

    protected void setPageOnQuery(int page, ParseQuery<T> query) {
        query.setLimit(this.objectsPerPage + 1);
        query.setSkip(this.objectsPerPage * page);
    }

    public void setTextKey(String textKey) {
        this.textKey = textKey;
    }

    public void setImageKey(String imageKey) {
        this.imageKey = imageKey;
    }

    public void setObjectsPerPage(int objectsPerPage) {
        this.objectsPerPage = objectsPerPage;
    }

    public int getObjectsPerPage() {
        return this.objectsPerPage;
    }

    public void setPaginationEnabled(boolean paginationEnabled) {
        this.paginationEnabled = paginationEnabled;
    }

    public void setPlaceholder(Drawable placeholder) {
        if (this.placeholder != placeholder) {
            this.placeholder = placeholder;
            for (ParseImageView imageView : this.imageViewSet.keySet()) {
                if (imageView != null) {
                    imageView.setPlaceholder(this.placeholder);
                }
            }
        }
    }

    public void setAutoload(boolean autoload) {
        if (this.autoload != autoload) {
            this.autoload = autoload;
            if (this.autoload && !this.dataSetObservers.isEmpty() && this.objects.isEmpty()) {
                loadObjects();
            }
        }
    }

    public void addOnQueryLoadListener(OnQueryLoadListener<T> listener) {
        this.onQueryLoadListeners.add(listener);
    }

    public void removeOnQueryLoadListener(OnQueryLoadListener<T> listener) {
        this.onQueryLoadListeners.remove(listener);
    }

    private View getDefaultView(Context context) {
        if (this.itemResourceId != null) {
            return View.inflate(context, this.itemResourceId.intValue(), null);
        }
        LinearLayout view = new LinearLayout(context);
        view.setPadding(8, 4, 8, 4);
        ParseImageView imageView = new ParseImageView(context);
        imageView.setId(android.R.id.icon);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(50, 50));
        view.addView(imageView);
        TextView textView = new TextView(context);
        textView.setId(android.R.id.text1);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        textView.setPadding(8, 0, 0, 0);
        view.addView(textView);
        return view;
    }

    private int getPaginationCellRow() {
        return this.objects.size();
    }

    private boolean shouldShowPaginationCell() {
        return this.paginationEnabled && this.objects.size() > 0 && this.hasNextPage;
    }

    private void notifyOnLoadingListeners() {
        for (OnQueryLoadListener<T> listener : this.onQueryLoadListeners) {
            listener.onLoading();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyOnLoadedListeners(List<T> objects, Exception e) {
        for (OnQueryLoadListener<T> listener : this.onQueryLoadListeners) {
            listener.onLoaded(objects, e);
        }
    }
}
