package com.example.optos.bl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.optos.dto.ResponseLOTDto;
import com.example.optos.dto.ResponseLTDto;
import com.example.optos.entity.OpcionesTratamientoDao;
import com.example.optos.entity.TratamientoDao;
import com.example.optos.entity.repository.OpcionesTratamientoRepository;
import com.example.optos.entity.repository.TratamientoRepository;

@Service
public class TratamientoBl {

    @Autowired
    private TratamientoRepository tratamientoRepository;
    @Autowired
    private OpcionesTratamientoRepository opcionesTratamientoRepository;

    public List<ResponseLTDto> listarTratamientos(){
        try{
            List<TratamientoDao> tratamientoDao = tratamientoRepository.allTratamientos();
            List<ResponseLTDto> responseLTDto = tratamientoDao.stream().map(t -> new ResponseLTDto(t.getIdTratamiento(),t.getNombre())).toList();
            return responseLTDto;

        }catch (Exception e){
            e.printStackTrace();
            return null;
            
        }
       

    }

    public List<ResponseLOTDto> listarOpcionesTratamientos(Long idTratamiento){
        try{
            List<OpcionesTratamientoDao> opcionesTratamientoDao = opcionesTratamientoRepository.allOpcionesTratamientos(idTratamiento);
            List<ResponseLOTDto> responseLOTDto = opcionesTratamientoDao.stream().map(o -> new ResponseLOTDto(o.getIdOpcionesTratamiento(),o.getOpcion())).toList();
            return responseLOTDto;

        }catch (Exception e){
            e.printStackTrace();
            return null;
            
        }
       

    }


    
}
