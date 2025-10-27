package com.cardview;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import anywheresoftware.b4a.BA;
import java.util.ArrayList;
import java.util.List;

@BA.ActivityObject
/* loaded from: classes.dex */
public class MoviesAdapter extends RecyclerView.Adapter<MyViewHolder> {
    private String EventName;
    private BA ba;
    private List<Movie> moviesList;

    public interface OnStartDragListener {
        void onStartDrag(RecyclerView.ViewHolder viewHolder);
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        private ImageView ImageView;

        public MyViewHolder(View view) {
            super(view);
            this.ImageView = (ImageView) view.findViewById(R.id.ImageView);
        }
    }

    public MoviesAdapter(List<Movie> list, BA ba, String str) {
        this.moviesList = list;
        this.ba = ba;
        this.EventName = str.toLowerCase(BA.cul);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new MyViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cardview, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(MyViewHolder myViewHolder, final int i) {
        myViewHolder.ImageView.setImageBitmap(this.moviesList.get(i).getImage().getObject());
        myViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.cardview.MoviesAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MoviesAdapter.this.ba.subExists(MoviesAdapter.this.EventName + "_click")) {
                    MoviesAdapter.this.ba.raiseEvent(view, MoviesAdapter.this.EventName + "_click", Integer.valueOf(i));
                }
            }
        });
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.moviesList.size();
    }

    public void setItems(List<Movie> list) {
        this.moviesList = new ArrayList(list);
    }
}
