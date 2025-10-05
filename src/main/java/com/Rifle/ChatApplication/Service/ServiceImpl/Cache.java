package com.Rifle.ChatApplication.Service.ServiceImpl;

import com.Rifle.ChatApplication.Domain.User;

import java.util.concurrent.ConcurrentHashMap;

public class Cache {

    // thread-safe hashmap
    private final ConcurrentHashMap<Long, User> cache = new ConcurrentHashMap<>();

    // private class constructor
    private Cache(){};

    private static class Holder{
        private static final Cache INSTANCE = new Cache();
    }

    // method to get the instance of this singleton class
    public static Cache getInstance(){
        return Holder.INSTANCE;
    }

    // method to retrieve user from cache by give id
    public User getId(Long id){
        return cache.get(id);
    }

    // method to put the user in the cache
    public void put(Long id, User user){
        cache.put(id, user);
    }

    // method to check if the cache contain the user
    public Boolean contains(Long id){
        return cache.containsKey(id);
    }
}
