package com.example.taskguard.service;
import java.security.Key;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.taskguard.entity.SystemAccountEntity;
import com.example.taskguard.exception.ResourceNotFoundException;
import com.example.taskguard.repositories.SystemAccountRepository;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class SystemAccountService {
     @Value("${jwt.secret}")
    private String secret;
    @Value("${jwt.exp}")
    private long exp;
    @Autowired
    SystemAccountRepository sar;
     @Autowired
    public PasswordEncoder passwordEncoder;

     public SystemAccountEntity saveData(SystemAccountEntity data) {
        
        String BycropPass=passwordEncoder.encode(data.getPasswordhash());
        data.setPasswordhash(BycropPass);

        return sar.save(data);
    }

    public List<SystemAccountEntity> getAllData() {
        return sar.findAll();
    }
    public SystemAccountEntity getUserDetails(long  id){
        return sar.findById(id).orElseThrow(()->new ResourceNotFoundException("system account not found"));
    }
    public SystemAccountEntity updateDatabase(long  id,SystemAccountEntity data){
        SystemAccountEntity viewData=sar.findById(id).orElseThrow(()->new ResourceNotFoundException("system account not found"));
        
        viewData.setGmail(data.getGmail());
        viewData.setPasswordhash(data.getPasswordhash());
        viewData.setFullname(data.getFullname());
        viewData.setDomainrole(data.getDomainrole());
        viewData.setIsactive(data.getIsactive());
        viewData.setCreatedat(data.getCreatedat());
        return sar.save(viewData);
    
    }
    public SystemAccountEntity getDelete(long  id){
SystemAccountEntity d=sar.findById(id).orElseThrow(()->new ResourceNotFoundException("system account not found"));
sar.delete(d);
return d;
    }
    public SystemAccountEntity patchAccount(long id, SystemAccountEntity data) {

    SystemAccountEntity existing = sar.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException( "system account not found"));

    if (data.getGmail() != null)
        existing.setGmail(data.getGmail());

    if (data.getPasswordhash() != null)
        existing.setPasswordhash(data.getPasswordhash());

    if (data.getFullname() != null)
        existing.setFullname(data.getFullname());

    if (data.getDomainrole() != null)
        existing.setDomainrole(data.getDomainrole());

    if (data.getIsactive() != null)
        existing.setIsactive(data.getIsactive());

    if (data.getCreatedat() != null)
        existing.setCreatedat(data.getCreatedat());

    return sar.save(existing);
}
public SystemAccountEntity register(SystemAccountEntity user) {

    user.setPasswordhash(passwordEncoder.encode(user.getPasswordhash()));

    return sar.save(user);
}
public String generateToken(String Gmail){
        return Jwts.builder()
                    .subject(Gmail)
                    .issuedAt(new Date())
                    .expiration(new Date(System.currentTimeMillis()+exp))
                    .signWith(getKey())
                    .compact();
    }
    private Key getKey(){
        return Keys.hmacShaKeyFor(secret.getBytes());
    }
    }

