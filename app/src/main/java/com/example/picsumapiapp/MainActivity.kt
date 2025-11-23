package com.example.picsumapiapp

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.codepath.asynchttpclient.AsyncHttpClient
import com.codepath.asynchttpclient.callback.JsonHttpResponseHandler
import com.example.picsumapiapp.model.PicsumPhoto
import com.example.picsumapiapp.ui.PhotosAdapter
import okhttp3.Headers
import org.json.JSONArray

class MainActivity : AppCompatActivity() {

    private lateinit var rvPhotos: RecyclerView
    private lateinit var adapter: PhotosAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvPhotos = findViewById(R.id.rvPhotos)
        adapter = PhotosAdapter(mutableListOf())
        rvPhotos.layoutManager = LinearLayoutManager(this)
        rvPhotos.adapter = adapter

        fetchPhotos()
    }

    private fun fetchPhotos() {
        val url = "https://picsum.photos/v2/list?page=1&limit=50"
        val client = AsyncHttpClient()

        client.get(url, object : JsonHttpResponseHandler() {
            override fun onSuccess(statusCode: Int, headers: Headers, json: JSON) {
                val arr: JSONArray = json.jsonArray
                val list = mutableListOf<PicsumPhoto>()
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    list.add(
                        PicsumPhoto(
                            id = o.getString("id"),
                            author = o.getString("author"),
                            width = o.getInt("width"),
                            height = o.getInt("height"),
                            downloadUrl = o.getString("download_url")
                        )
                    )
                }
                runOnUiThread { adapter.setData(list) }
            }

            override fun onFailure(
                statusCode: Int,
                headers: Headers?,
                response: String?,
                throwable: Throwable?
            ) {
                Log.e("Picsum", "Request failed $statusCode: ${throwable?.message}")
                runOnUiThread {
                    Toast.makeText(
                        this@MainActivity,
                        "API failed ($statusCode)",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        })
    }
}
