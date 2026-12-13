package com.bptn.weatherapp.jpa;

import java.sql.Timestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "\"favouriteCity\"")
public class FavouriteCity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "\"favouriteCityId\"")
	private Integer favouriteCityId;

	@Column(name = "\"createdOn\"")
	private Timestamp createdOn;

	@ManyToOne
	@JoinColumn(name = "\"cityId\"")
	@JsonManagedReference
	private City city;

	@ManyToOne
	@JoinColumn(name = "\"userId\"")
	@JsonIgnore
	private User user;

	public FavouriteCity() {
	}

	public Integer getFavouriteCityId() {
		return favouriteCityId;
	}

	public void setFavouriteCityId(Integer favouriteCityId) {
		this.favouriteCityId = favouriteCityId;
	}

	public Timestamp getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(Timestamp createdOn) {
		this.createdOn = createdOn;
	}

	public City getCity() {
		return city;
	}

	public void setCity(City city) {
		this.city = city;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "FavouriteCity{" + "favouriteCityId=" + favouriteCityId + ", createdOn=" + createdOn + ", city=" + city
				+ '}';
	}
}
