package villagrana.edwing.ejemploauthfirebase.presentation.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import villagrana.edwing.ejemploauthfirebase.presentation.model.Artist

class HomeViewModel: ViewModel() {
    private var db: FirebaseFirestore = Firebase.firestore

    private val _artist: MutableStateFlow<List<Artist>> = MutableStateFlow<List<Artist>>(emptyList())
    val artists: StateFlow<List<Artist>> = _artist

    init {
        getArtists()
    }

    private fun getArtists(){
        viewModelScope.launch {
            val result: List<Artist> = withContext(Dispatchers.IO){
                getAllArtists()
            }
            _artist.value = result
        }
    }

    private suspend fun getAllArtists(): List<Artist>{
        return try {
            db.collection("artists")
                .get()
                .await()
                .documents
                .mapNotNull {
                        snapshot -> snapshot.toObject(Artist::class.java)
                }
        } catch (e: Exception){
            Log.i("aris", e.toString())
            emptyList()
        }

    }
}