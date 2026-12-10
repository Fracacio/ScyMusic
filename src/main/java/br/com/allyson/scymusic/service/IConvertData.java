package br.com.allyson.scymusic.service;

public interface IConvertData {
    <T> T getData(String json, Class<T> clas);
}
