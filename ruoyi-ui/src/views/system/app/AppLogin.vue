<script setup>

</script>

<template>
  <div class="public-page">
    <el-form ref="form" :model="form" :rules="rules" class="login-box">
      <h3 class="login-title">欢迎登录</h3>
      <el-form-item label="账号" prop="name">
        <el-input type="text" placeholder="请输入用户名" v-model="form.username"></el-input>
      </el-form-item>
      <el-form-item label="密码" prop="password">
        <el-input type="password" placeholder="请输入密码" v-model="form.password"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="submitForm('form')">登录</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script>
import {getInfo, login} from "@/api/AppLogin"
import { getToken_2, setToken_2, removeToken } from '@/utils/auth'
export default {
  name: 'Login',
  data() {
    return {
      form: {
        username: '',
        password: ''
      },
      rules: {
        username: [{
          required: true,
          message: '请输入用户名',
          trigger: 'blur'
        }],
        password: [{
          required: true,
          message: '请输入密码',
          trigger: 'blur'
        }]
      }
    }
  },
  mounted() {
    //this.getuserinfo();
    this.checkToken();
  },
  methods: {
    submitForm(formName) {
      this.loading = true;
      this.$refs[formName].validate((valid) => {
         if(valid){
           console.log(this.form);
           login(this.form.username,this.form.password).then(response => {
             console.log(response);
             console.log(response.data.token);
             console.log(getToken_2());
             setToken_2(response.data.token)
             this.$router.push({ name: 'appindex' });
             // this.busdevList = response.rows
             // this.total = response.total
             this.loading = false
           })
        }
       // this.$router.push({ path: "/@views/system/app"}).catch(()=>{})


      });
    },
    getuserinfo(){
     var token= getToken_2()
      console.log(token);
      if(token!=null&&token!=""){
        getInfo().then(response => {
          console.log(response);
        })
      }

    },
    checkToken(){
      // alert(getToken_2())
      if(getToken_2()!=null&&getToken_2()!=""){
        //this.$router.push({ path: "app/index"}).catch(()=>{})
       this.$router.push({ name: 'appindex' });

      }
    }
  }
}
</script>

<style lang="scss" scoped>
.login-box {
  width: 300px;
  margin: 120px auto;
  border: 1px solid #DCDFE6;
  padding: 20px;
  border-radius: 5px;
  box-shadow: 0 0 30px #DCDFE6;
}

.login-title {
  text-align: center;
}
</style>

