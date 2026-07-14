package com.anu.vo;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@SuppressWarnings("serial")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class IPLPlayerVO  implements Serializable
{
		private  Integer pid;
		private String pname;
		private  Integer  age;
		private   String role;
		private IPLTeamVO  team;  //To build  many to one  Association
		
		
		@Override
		public String toString() {
			return "IPLPlayer [pid=" + pid + ", pname=" + pname + ", age=" + age + ", role=" + role + "]";
		}

	


}
