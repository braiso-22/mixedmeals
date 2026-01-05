package com.github.braiso22.mixedmeals.wok.domain

@JvmInline
value class OutPutBottles(
    val value: Int
){
    init{
        require(value in 0..64){
            "OutPutBottles must be between 0 and 64"
        }
    }
}