<template> 


    <div>
        <div class="row card-container">
            <div class="col room-card" v-for="room in rooms" :key="room.roomId">
                <div class="room-info">
                
                         <div class="room-image">
                            <img :src="require('@/assets/a01.png')" alt="Room image" class="room-img" />
                        </div>

        		<div class="room-name"><a :href="'#room/' +  room.roomId"  target="_blank" class="room-link">{{ room.propertyId }}</a></div>
		  	        		<div class="room-detail">{{ room.roomType }}</div>
	        		<div class="room-detail">{{ room.pricePerNight }}</div>
	        		<div class="room-detail">{{ room.availabilityStatus }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        rooms: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.room-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.room-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.room-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.room-info {
    margin-top: 0px;
}

.room-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.room-details p {
    margin-top: 0px;
    text-align: left;
}

.room-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.room-image {
	height: 200px;

}

.room-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
