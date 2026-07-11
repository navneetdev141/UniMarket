package com.example.unimarket.data.local

import androidx.room.TypeConverter

class Converters {

    @TypeConverter
    fun fromList(list: List<String>): String{
        return list.joinToString("|")
    }

    @TypeConverter
    fun fromString(data: String): List<String>{
        return if(data.isEmpty()) emptyList()  else data.split("|")
    }
}