package com.paradiseview.hotel.ui.rooms

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class RoomDetailFragmentArgs(
  public val hotelId: String,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("hotelId", this.hotelId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("hotelId", this.hotelId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): RoomDetailFragmentArgs {
      bundle.setClassLoader(RoomDetailFragmentArgs::class.java.classLoader)
      val __hotelId : String?
      if (bundle.containsKey("hotelId")) {
        __hotelId = bundle.getString("hotelId")
        if (__hotelId == null) {
          throw IllegalArgumentException("Argument \"hotelId\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"hotelId\" is missing and does not have an android:defaultValue")
      }
      return RoomDetailFragmentArgs(__hotelId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): RoomDetailFragmentArgs {
      val __hotelId : String?
      if (savedStateHandle.contains("hotelId")) {
        __hotelId = savedStateHandle["hotelId"]
        if (__hotelId == null) {
          throw IllegalArgumentException("Argument \"hotelId\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"hotelId\" is missing and does not have an android:defaultValue")
      }
      return RoomDetailFragmentArgs(__hotelId)
    }
  }
}
