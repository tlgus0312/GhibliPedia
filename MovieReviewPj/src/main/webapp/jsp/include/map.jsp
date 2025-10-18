<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<style>
.container2 {
	display: flex;
	width: 80%;
	height: 80%;
	background-color: #fff;
	box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
	border-radius: 10px;
}

.left-side {
	flex: 1;
	background-color: #eaeaea;
	border-radius: 10px 0 0 10px;
	overflow: hidden;
}

#map {
	width: 100%;
	height: 100%;
}

.right-side {
	flex: 1.5;
	padding: 20px;
	display: flex;
	flex-direction: column;
	justify-content: center;
}

.right-side h2 {
	font-size: 24px;
	margin-bottom: 10px;
}

.right-side p {
	font-size: 16px;
	margin-bottom: 15px;
}

.ads {
	margin-bottom: 20px;
}

button {
	padding: 10px 20px;
	font-size: 16px;
	background-color: #007bff;
	color: white;
	border: none;
	border-radius: 5px;
	cursor: pointer;
	transition: background-color 0.3s;
}

button:hover {
	background-color: #0056b3;
}
</style>

<section>
	<div class="container2">
		<!-- 지도 앱 -->
		<div class="left-side">
			<div id="map"></div>
		</div>
		<div class="right-side">
			<h2>크리스마스 지브리 OST 콘서트</h2>
			<p>가는 곳: 서울시 송파구 올림픽로 300 롯데월드몰 8층 롯데콘서트홀</p>
			<p>디 오케스트라 - 서울</p>

			<div class="ads">
				<p>광고</p>
			</div>
			<button
				onclick="window.location.href='https://www.lotteconcerthall.com/kor/Performance/ConcertDetails/260544'">예매하러가기</button>
		</div>
	</div>
	<script type="text/javascript" async defer
		src="https://maps.googleapis.com/maps/api/js?key=AIzaSyCmwTfkpog2IKo-JqZma6VTHFU7u4xP5Do&callback=initMap&libraries=marker"></script>
	<script>
		function initMap() {
			const mapContainer = document.getElementById("map");

			// #map 요소가 없는 경우 로그 출력 및 함수 종료
			if (!mapContainer) {
				console.error("Map container not found in DOM.");
				return;
			}

			const concertLocation = {
				lat : 37.5139,
				lng : 127.1025
			};

			// 기존 지도 초기화
			if (map) {
				map = null;
				mapContainer.innerHTML = ""; // 기존 내용을 제거
			}

			// 새 지도 생성
			map = new google.maps.Map(mapContainer, {
				zoom : 15,
				center : concertLocation,
			});

			// 마커 추가
			new google.maps.Marker({
				position : concertLocation,
				map : map,
			});
		}
		/*function initMap() {
			
		 var concertLocation = { lat: 37.5139, lng: 127.1025 };
		  var map = new google.maps.Map(document.getElementById('map'), {
		    zoom: 15,
		    center: concertLocation
		    });
		
		  var marker = new google.maps.Map({
		    position: concertLocation,
		    map: map
		  });
		  infoWindow.open(map, marker);
		  }/*async function initMap() {
		  // The location of Uluru
		  const position = { lat: 37.5139, lng: 127.1025};
		  // Request needed libraries.
		  //@ts-ignore
		  const { Map } = await google.maps.importLibrary("maps");
		  const { AdvancedMarkerElement } = await google.maps.importLibrary("marker");

		  // The map, centered at Uluru
		  map = new Map(document.getElementById("map"), {
		    zoom: 4,
		    center: position,
		    mapId: "DEMO_MAP_ID",
		  });

		  // The marker, positioned at Uluru
		  const marker = new AdvancedMarkerElement({
		    map: map,
		    position: position,
		  });
		}

		initMap(); */
	</script>



</section>
